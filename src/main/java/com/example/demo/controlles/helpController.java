package com.example.demo.controlles;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller

public class helpController {
    @GetMapping("/help")
    public String help(Model model) {
        return "help";
    }

}
