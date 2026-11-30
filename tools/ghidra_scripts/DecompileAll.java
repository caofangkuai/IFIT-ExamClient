//@category Analysis
//@keybinding
//@menupath
//@toolbar
//
// Headless bulk decompiler: exports every function of the current program as
// pseudo-C, plus an index (functions.txt), strings, imports/exports and metadata.
//
// Usage (analyzeHeadless -postScript):
//   DecompileAll.java <outDir> [minFuncBytes] [split|merged]
//

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

import ghidra.app.decompiler.*;
import ghidra.app.script.GhidraScript;
import ghidra.program.model.address.Address;
import ghidra.program.model.listing.*;
import ghidra.program.model.mem.Memory;
import ghidra.program.model.mem.MemoryBlock;
import ghidra.program.model.symbol.*;
import ghidra.program.model.lang.Language;
import ghidra.util.task.ConsoleTaskMonitor;
import ghidra.util.task.TaskMonitor;

public class DecompileAll extends GhidraScript {

	private static final int DECOMPILE_TIMEOUT_SEC = 120;

	@Override
	public void run() throws Exception {
		String[] args = getScriptArgs();
		if (args.length < 1) {
			printerr("usage: DecompileAll <outDir> [minFuncBytes] [split|merged]");
			return;
		}
		Path outDir = Paths.get(args[0]);
		int minSize = args.length > 1 ? Integer.parseInt(args[1]) : 0;
		boolean split = args.length > 2 && "split".equalsIgnoreCase(args[2]);

		Files.createDirectories(outDir);
		Path srcDir = outDir.resolve("src");
		Files.createDirectories(srcDir);

		DecompInterface ifc = new DecompInterface();
		DecompileOptions opts = new DecompileOptions();
		opts.setEliminateUnreachable(true);
		opts.setMaxPayloadMBytes(64);
		ifc.setOptions(opts);
		ifc.toggleCCode(true);
		ifc.toggleSyntaxTree(true);
		ifc.setSimplificationStyle("decompile");

		TaskMonitor mon = new ConsoleTaskMonitor();
		if (!ifc.openProgram(currentProgram)) {
			printerr("DecompInterface failed to open program: " + ifc.getLastMessage());
			return;
		}

		FunctionManager fm = currentProgram.getFunctionManager();
		List<Function> funcs = new ArrayList<>();
		for (Function f : fm.getFunctions(true)) {
			if (f.isExternal() || f.isThunk()) {
				continue;
			}
			if (f.getBody().getNumAddresses() < minSize) {
				continue;
			}
			funcs.add(f);
		}
		funcs.sort(Comparator.comparing(a -> a.getEntryPoint().getOffset()));

		PrintWriter index = new PrintWriter(
			new OutputStreamWriter(new FileOutputStream(outDir.resolve("functions.txt").toFile()),
				StandardCharsets.UTF_8));
		index.println("# address\tbytes\tname\tsignature\tfile");
		PrintWriter merged = new PrintWriter(
			new OutputStreamWriter(new FileOutputStream(outDir.resolve("src_all.c").toFile()),
				StandardCharsets.UTF_8));

		int ok = 0, fail = 0, skipped = 0;
		Map<String, Integer> byName = new LinkedHashMap<>();

		for (Function f : funcs) {
			if (monitor.isCancelled()) {
				break;
			}
			String c = null;
			try {
				DecompileResults res = ifc.decompileFunction(f, DECOMPILE_TIMEOUT_SEC, mon);
				if (res != null && res.decompileCompleted() && res.getDecompiledFunction() != null) {
					c = res.getDecompiledFunction().getC();
				}
				else if (res != null && res.getErrorMessage() != null) {
					printerr("  decompile error " + f.getName() + ": " + res.getErrorMessage());
				}
			}
			catch (Exception e) {
				printerr("  exception " + f.getName() + ": " + e);
			}

			String baseName = safeName(f.getName());
			String fileName = baseName + ".c";
			int n = byName.merge(baseName, 1, Integer::sum);
			if (n > 1) {
				fileName = baseName + "_" + n + ".c";
			}

			if (c == null || c.trim().isEmpty()) {
				skipped++;
				index.println(f.getEntryPoint() + "\t" + f.getBody().getNumAddresses() + "\t" + f.getName()
						+ "\t<decompile failed>\t");
				continue;
			}
			ok++;

			String header = "/* " + f.getName() + " @ " + f.getEntryPoint() + " (" + f.getBody().getNumAddresses()
					+ " bytes) */\n";
			if (split) {
				try (Writer w = new BufferedWriter(new OutputStreamWriter(
						new FileOutputStream(srcDir.resolve(fileName).toFile()), StandardCharsets.UTF_8))) {
					w.write(header);
					w.write(c);
					w.write("\n");
				}
			}
			merged.write(header);
			merged.write(c);
			merged.write("\n\n");

			index.println(f.getEntryPoint() + "\t" + f.getBody().getNumAddresses() + "\t" + f.getName() + "\t"
					+ (f.getPrototypeString(true, true)) + "\t" + fileName);
		}
		index.close();
		merged.close();
		ifc.dispose();

		// ---- strings ----
		try (PrintWriter sw = new PrintWriter(new OutputStreamWriter(
				new FileOutputStream(outDir.resolve("strings.txt").toFile()), StandardCharsets.UTF_8))) {
			DataIterator it = currentProgram.getListing().getDefinedData(true);
			while (it.hasNext()) {
				Data d = it.next();
				Object v = d.getValue();
				if (v != null) {
					sw.println(d.getAddress() + "\t" + d.getDataType().getName() + "\t" + v.toString()
							.replace("\n", "\\n").replace("\r", "\\r").replace("\t", "\\t"));
				}
			}
		}

		// ---- imports / exports ----
		try (PrintWriter iw = new PrintWriter(new OutputStreamWriter(
				new FileOutputStream(outDir.resolve("imports.txt").toFile()), StandardCharsets.UTF_8))) {
			SymbolIterator si = currentProgram.getSymbolTable().getExternalSymbols();
			while (si.hasNext()) {
				Symbol s = si.next();
				iw.println(s.getSymbolType() + "\t" + s.getName() + "\t" + s.getAddress());
			}
		}
		try (PrintWriter ew = new PrintWriter(new OutputStreamWriter(
				new FileOutputStream(outDir.resolve("exports.txt").toFile()), StandardCharsets.UTF_8))) {
			for (Symbol s : currentProgram.getSymbolTable().getAllSymbols(false)) {
				if (s.isExternalEntryPoint()) {
					ew.println(s.getName() + "\t" + s.getAddress());
				}
			}
		}

		// ---- metadata ----
		try (PrintWriter mw = new PrintWriter(new OutputStreamWriter(
				new FileOutputStream(outDir.resolve("metadata.txt").toFile()), StandardCharsets.UTF_8))) {
			Language lang = currentProgram.getLanguage();
			mw.println("name: " + currentProgram.getName());
			mw.println("language: " + lang.getLanguageID() + " / "
					+ currentProgram.getCompilerSpec().getCompilerSpecID());
			mw.println("format: " + currentProgram.getExecutableFormat());
			mw.println("md5: " + currentProgram.getExecutableMD5());
			mw.println("functions_total: " + fm.getFunctionCount());
			mw.println("functions_decompiled: " + ok);
			mw.println("functions_failed: " + (fail + skipped));
			mw.println("memory_blocks:");
			for (MemoryBlock b : currentProgram.getMemory().getBlocks()) {
				mw.println("  " + b.getName() + "  " + b.getStart() + "-" + b.getEnd() + "  r"
						+ (b.isRead() ? 1 : 0) + "w" + (b.isWrite() ? 1 : 0) + "x" + (b.isExecute() ? 1 : 0)
						+ "  size=" + b.getSize());
			}
		}

		println("DECOMPILE_DONE " + currentProgram.getName() + " ok=" + ok + " failed=" + (fail + skipped));
	}

	private static String safeName(String n) {
		StringBuilder sb = new StringBuilder();
		for (char c : n.toCharArray()) {
			if (Character.isLetterOrDigit(c) || c == '_' || c == '$' || c == '@') {
				sb.append(c);
			}
			else {
				sb.append('_');
			}
		}
		String s = sb.toString();
		if (s.length() > 120) {
			s = s.substring(0, 100) + "_" + Integer.toHexString(s.hashCode());
		}
		if (s.isEmpty()) {
			s = "func";
		}
		return s;
	}
}
