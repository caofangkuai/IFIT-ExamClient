/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.controller.manager;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class IndexController {
    @GetMapping(value={""})
    public String downloadExamClient() {
        return "downloadExamClient";
    }

    @GetMapping(value={"index"})
    public String index() {
        return "index";
    }
}

