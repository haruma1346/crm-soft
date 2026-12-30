package com.cybersoft.crm.controller;

import com.cybersoft.crm.entity.User;
import com.cybersoft.crm.service.AuthHelper;
import com.cybersoft.crm.service.RoleService;
import com.cybersoft.crm.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private RoleService roleService;

    @Autowired
    private AuthHelper authHelper;

    @GetMapping("")
    public String list(Model model) {
        model.addAttribute("users", userService.getAllUsers());
        model.addAttribute("currentUser", authHelper.currentUser());
        model.addAttribute("pageTitle", "Quản lý thành viên");
        model.addAttribute("activeMenu", "users");
        model.addAttribute("isAdmin", authHelper.isAdmin());
        return "user/list";
    }

    @GetMapping("/add")
    public String add(Model model) {
        model.addAttribute("user", new User());
        model.addAttribute("roles", roleService.getAllRoles());
        model.addAttribute("currentUser", authHelper.currentUser());
        model.addAttribute("pageTitle", "Thêm thành viên");
        model.addAttribute("activeMenu", "users");
        return "user/form";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable int id, Model model) {
        User user = userService.getUserById(id);
        if (user == null) {
            return "redirect:/users";
        }
        model.addAttribute("user", user);
        model.addAttribute("roles", roleService.getAllRoles());
        model.addAttribute("currentUser", authHelper.currentUser());
        model.addAttribute("pageTitle", "Sửa thành viên");
        model.addAttribute("activeMenu", "users");
        return "user/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute User user, Model model) {
        try {
            userService.saveUser(user);
            return "redirect:/users";
        } catch (IllegalArgumentException ex) {
            model.addAttribute("user", user);
            model.addAttribute("roles", roleService.getAllRoles());
            model.addAttribute("currentUser", authHelper.currentUser());
            model.addAttribute("pageTitle", user.getId() > 0 ? "Sửa thành viên" : "Thêm thành viên");
            model.addAttribute("activeMenu", "users");
            model.addAttribute("error", ex.getMessage());
            return "user/form";
        }
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable int id, Model model) {
        boolean deleted = userService.deleteUser(id);
        if (!deleted) {
            // Còn project/task gắn với user → không xóa được
            return "redirect:/users?error=in_use";
        }
        return "redirect:/users";
    }
}
