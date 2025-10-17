package com.timo.store.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class HomeController {
    @RequestMapping("/")
    public String index(Model model) {
        model.addAttribute("name", "Timo");

        return "index";
    }
    @RequestMapping("/h")
    public String sayHello() {
        return "index.html";
    }
}
