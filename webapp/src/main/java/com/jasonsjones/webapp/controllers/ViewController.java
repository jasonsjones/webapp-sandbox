package com.jasonsjones.webapp.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ViewController {

    @GetMapping("/")
    public String index() {
        return "pages/index";
    }

    @GetMapping("/about")
    public String about() {
        return "pages/about";
    }
}
