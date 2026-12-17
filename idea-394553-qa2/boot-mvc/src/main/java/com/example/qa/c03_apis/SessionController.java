package com.example.qa.c03_apis;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.SessionAttributes;

import java.util.ArrayList;

// Target A
@Controller
@SessionAttributes("cart")
public class SessionController {

    @GetMapping("/cart")
    public String cart(Model model) {
        model.addAttribute("cart", new ArrayList<String>());
        return "c03/cart";
    }
}
