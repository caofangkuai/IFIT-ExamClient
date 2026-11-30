/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.commons.util;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

class RunThread
extends Thread {
    private static final Logger log = LoggerFactory.getLogger(RunThread.class);
    InputStream is;
    String printType;

    RunThread(InputStream is, String printType) {
        this.is = is;
        this.printType = printType;
    }

    @Override
    public void run() {
        try {
            InputStreamReader isr = new InputStreamReader(this.is, "GBK");
            BufferedReader br = new BufferedReader(isr);
            String line = null;
            while ((line = br.readLine()) != null) {
                log.info(this.printType + ">" + line);
            }
        }
        catch (IOException ioe) {
            ioe.printStackTrace();
        }
    }
}

