package com.cybersoft.crm.controller;

import com.cybersoft.crm.entity.Role;
import com.cybersoft.crm.service.AuthHelper;
import com.cybersoft.crm.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/roles")
public class RoleController {

    @Autowired
    private RoleService roleService;

    @Autowired
    private AuthHelper authHelper;

    @GetMapping("")
    public String list(Model model) {
        model.addAttribute("roles", roleService.getAllRoles());
        model.addAttribute("currentUser", authHelper.currentUser());
        model.addAttribute("pageTitle", "Quản lý quyền");
        model.addAttribute("activeMenu", "roles");
        return "role/list";
    }

    @GetMapping("/add")
    public String add(Model model) {
        model.addAttribute("role", new Role());
        model.addAttribute("currentUser", authHelper.currentUser());
        model.addAttribute("pageTitle", "Thêm quyền");
        model.addAttribute("activeMenu", "roles");
        return "role/form";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable int id, Model model) {
        Role role = roleService.getById(id);
        if (role == null) {
            return "redirect:/roles";
        }
        model.addAttribute("role", role);
        model.addAttribute("currentUser", authHelper.currentUser());
        model.addAttribute("pageTitle", "Sửa quyền");
        model.addAttribute("activeMenu", "roles");
        return "role/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Role role) {
        roleService.save(role);
        return "redirect:/roles";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable int id) {
        if (!roleService.delete(id)) {
            return "redirect:/roles?error=in_use";
        }
        return "redirect:/roles";
    }
}
