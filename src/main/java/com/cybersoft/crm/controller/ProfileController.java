package com.cybersoft.crm.controller;

import com.cybersoft.crm.entity.User;
import com.cybersoft.crm.service.AuthHelper;
import com.cybersoft.crm.service.StatsService;
import com.cybersoft.crm.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/profile")
public class ProfileController {

    @Autowired
    private AuthHelper authHelper;

    @Autowired
    private UserService userService;

    @Autowired
    private StatsService statsService;

    @GetMapping("")
    public String profile(Model model) {
        User current = authHelper.currentUser();
        model.addAttribute("user", current);
        model.addAttribute("stats", statsService.statsForUser(current));
        model.addAttribute("currentUser", current);
        model.addAttribute("pageTitle", "Tài khoản cá nhân");
        model.addAttribute("activeMenu", "profile");
        return "profile";
    }

    @PostMapping("/save")
    public String save(@RequestParam String fullname,
                       @RequestParam(required = false) String address,
                       @RequestParam(required = false) String phone,
                       @RequestParam(required = false) String password) {
        User current = authHelper.currentUser();
        if (current == null) {
            return "redirect:/login";
        }
        current.setFullname(fullname);
        current.setAddress(address);
        current.setPhone(phone);
        if (password != null && !password.isBlank()) {
            current.setPassword(password);
        }
        userService.saveUser(current);
        return "redirect:/profile";
    }
}
