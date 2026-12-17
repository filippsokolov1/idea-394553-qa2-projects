package com.example.kt

import org.springframework.stereotype.Controller
import org.springframework.ui.Model
import org.springframework.ui.set
import org.springframework.web.bind.annotation.GetMapping

@Controller
class KotlinController {

    @GetMapping("/kotlin")
    fun user(model: Model): String {
        // Target A
        model.addAttribute("user", "Alice")
        // Target B
        model["role"] = "admin"
        return "kt/user"
    }
}
