package com.jasonsjones.webapp.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.jasonsjones.webapp.views.Page;


@Controller
public class ViewController {

    @GetMapping("/")
    public String index(Model model) {
        Page page = new Page("WebApp Sandbox", "The home page of a Spring Boot webapp.");
        model.addAttribute("page", page);
        return "pages/index";
    }

    @GetMapping("/about")
    public String about(Model model) {
        Page page = new Page("About WebApp", "The about page of a Spring Boot webapp.");
        model.addAttribute("page", page);
        return "pages/about";
    }

    @GetMapping("/register")
    public String register(Model model) {
        Page page = new Page("Register User", "Register a new user account.");
        model.addAttribute("page", page);
        return "pages/register-user";
    }

    @GetMapping("/login")
    public String login(Model model) {
        Page page = new Page("Login", "Login to your account.");
        model.addAttribute("page", page);
        return "pages/login";
    }
}
