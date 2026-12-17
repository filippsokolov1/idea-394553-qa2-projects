package com.example.qa.c03_apis;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.reactive.result.view.Rendering;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class ApisController {

    @GetMapping("/apis/model")
    public String model(Model model) {
        // Target A
        model.addAttribute("modelAttr", 1);
        return "c03/apis";
    }

    @GetMapping("/apis/mav")
    public ModelAndView modelAndView() {
        ModelAndView mav = new ModelAndView("c03/apis");
        // Target B
        mav.addObject("mavAttr", 2);
        return mav;
    }

    @GetMapping("/apis/mav-ctor")
    public ModelAndView modelAndViewConstructor() {
        // Target C
        return new ModelAndView("c03/apis", "ctorAttr", 3);
    }

    @GetMapping("/apis/modelmap-ctor")
    public String modelMapConstructor() {
        // Target D
        ModelMap map = new ModelMap("mapCtorAttr", 4);
        System.out.println(map);
        return "c03/apis";
    }

    @PostMapping("/apis/flash")
    public String flash(RedirectAttributes redirectAttributes) {
        // Target E
        redirectAttributes.addFlashAttribute("flashAttr", 5);
        return "redirect:/apis/model";
    }

    // Target F
    @PostMapping("/apis/form")
    public String form(@ModelAttribute("formAttr") String value) {
        return "c03/apis";
    }

    // Target G
    @ModelAttribute(name = "globalAttr")
    public String globalAttr() {
        return "global";
    }

    public Rendering rendering() {
        // Target H
        return Rendering.view("c03/apis").modelAttribute("renderAttr", 6).build();
    }
}
