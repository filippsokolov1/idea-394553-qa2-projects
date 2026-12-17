package com.example.qa.c05_static;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class StaticController {

    @GetMapping("/folders")
    public String folders() {
        return "c05/folders";
    }

    @GetMapping("/js/clash/clash.js")
    @ResponseBody
    public String clash() {
        return "// served by a controller";
    }
}
