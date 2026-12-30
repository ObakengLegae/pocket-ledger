package com.pocketledger.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.LocalDate;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("appName", "PocketLedger");
        model.addAttribute("tagline", "Placeholder");
        model.addAttribute("today", LocalDate.now().toString());
        return "home";
    }

}
