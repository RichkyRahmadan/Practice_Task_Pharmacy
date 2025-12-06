package com.tugas5.apotek.controllers;

import com.tugas5.apotek.models.Login;
import com.tugas5.apotek.services.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class LoginController {

    @Autowired
    private LoginService loginService;

    @GetMapping("/register")
    public String showRegisterPage(Model model) {
        model.addAttribute("login", new Login());
        return "registrasi";
    }

    @PostMapping("/register")
    public String registerUser(@ModelAttribute("login") Login login) {
        loginService.registerUser(login);
        return "redirect:/login"; 
    }

    @GetMapping("/login")
    public String showLoginPage(Model model) {
        model.addAttribute("login", new Login());
        return "login";
    }

    @PostMapping("/login")
    public String loginUser(@ModelAttribute("login") Login login) {
        boolean isAuthenticated = loginService.loginUser(login.getUsername(), login.getPassword());
        if (isAuthenticated) {
            return "redirect:/home";
        } else {
            return "redirect:/login?error";
        }
    }
}