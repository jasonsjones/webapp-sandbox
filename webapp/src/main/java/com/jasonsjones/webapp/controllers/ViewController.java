package com.jasonsjones.webapp.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.jasonsjones.webapp.views.Page;


@Controller
public class ViewController {

    @GetMapping("/")
    public String index() {
        return "pages/index";
    }

    @GetMapping("/about")
    public String about(Model model) {
        Page page = new Page("About WebApp", "This is the about page of the WebApp.");
        model.addAttribute("page", page);
        return "pages/about";
    }
}
