package com.example.qa.c02_controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Map;

@Controller
public class OriginalController {

    @GetMapping("/original")
    public String original(ModelMap model) {
        // Target A
        model.addAttribute("test", null);
        return "c02/original";
    }

    @GetMapping("/map")
    public String map(Map<String, Object> model) {
        // Target C
        model.put("mapKey", 42);
        return "c02/original";
    }

    // Target H
    @GetMapping("/locals")
    public String locals(Model model) {
        // Target D
        String heading = "Locals page";
        model.addAttribute("heading", heading);
        // Target E
        System.out.println("plain text");
        return "c02/original";
    }

    @GetMapping("/param")
    public String param(Model model) {
        fillModel(model);
        return "c02/original";
    }

    private void fillModel(Model model) {
        // Target F
        model.addAttribute("paramAttr", 1);
    }

    // Target G
    @GetMapping("/query")
    public String query(Model model, String query) {
        model.addAttribute("query", query);
        return "c02/original";
    }
}
