package com.cybersoft.crm.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller 
public class AuthController {

    @GetMapping("/login")
    public String login() {
        // Trả về login.jsp 
        return "login"; 
    }
}