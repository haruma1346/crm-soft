package com.cybersoft.crm.controller;

import com.cybersoft.crm.service.AuthHelper;
import com.cybersoft.crm.service.StatsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    @Autowired
    private StatsService statsService;

    @Autowired
    private AuthHelper authHelper;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("stats", statsService.statsForCurrentUser());
        model.addAttribute("currentUser", authHelper.currentUser());
        model.addAttribute("pageTitle", "Dashboard");
        model.addAttribute("activeMenu", "dashboard");
        return "dashboard";
    }
}
