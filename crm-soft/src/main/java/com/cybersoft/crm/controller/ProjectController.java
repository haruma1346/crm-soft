package com.cybersoft.crm.controller;

import com.cybersoft.crm.entity.Project;
import com.cybersoft.crm.service.AuthHelper;
import com.cybersoft.crm.service.ProjectService;
import com.cybersoft.crm.service.StatsService;
import com.cybersoft.crm.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
@RequestMapping("/projects")
public class ProjectController {

    @Autowired
    private ProjectService projectService;

    @Autowired
    private UserService userService;

    @Autowired
    private StatsService statsService;

    @Autowired
    private AuthHelper authHelper;

    @GetMapping("")
    public String list(Model model) {
        model.addAttribute("projects", projectService.getVisibleProjects());
        model.addAttribute("currentUser", authHelper.currentUser());
        model.addAttribute("pageTitle", "Quản lý dự án");
        model.addAttribute("activeMenu", "projects");
        model.addAttribute("canManage", authHelper.isAdmin() || authHelper.isLeader());
        return "project/list";
    }

    @GetMapping("/add")
    public String add(Model model) {
        model.addAttribute("project", new Project());
        model.addAttribute("currentUser", authHelper.currentUser());
        model.addAttribute("pageTitle", "Thêm dự án");
        model.addAttribute("activeMenu", "projects");
        return "project/form";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable int id, Model model) {
        Project project = projectService.getById(id);
        if (project == null || !projectService.canManage(project)) {
            return "redirect:/projects";
        }
        model.addAttribute("project", project);
        model.addAttribute("currentUser", authHelper.currentUser());
        model.addAttribute("pageTitle", "Sửa dự án");
        model.addAttribute("activeMenu", "projects");
        return "project/form";
    }

    @GetMapping("/detail/{id}")
    public String detail(@PathVariable int id, Model model) {
        Project project = projectService.getById(id);
        if (project == null || !projectService.canView(project)) {
            return "redirect:/projects";
        }
        model.addAttribute("project", project);
        model.addAttribute("stats", statsService.statsForProject(project));
        model.addAttribute("members", project.getMembers());
        model.addAttribute("allMembers", userService.getMembers());
        model.addAttribute("canManage", projectService.canManage(project));
        model.addAttribute("currentUser", authHelper.currentUser());
        model.addAttribute("pageTitle", "Chi tiết dự án");
        model.addAttribute("activeMenu", "projects");
        return "project/detail";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Project project,
                       @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
                       @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        project.setStartDate(startDate);
        project.setEndDate(endDate);
        Project saved = projectService.saveProject(project);
        if (saved == null) {
            return "redirect:/projects";
        }
        return "redirect:/projects";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable int id) {
        projectService.deleteProject(id);
        return "redirect:/projects";
    }

    @PostMapping("/{id}/members/add")
    public String addMember(@PathVariable int id, @RequestParam int userId) {
        projectService.addMember(id, userId);
        return "redirect:/projects/detail/" + id;
    }

    @GetMapping("/{id}/members/remove/{userId}")
    public String removeMember(@PathVariable int id, @PathVariable int userId) {
        projectService.removeMember(id, userId);
        return "redirect:/projects/detail/" + id;
    }
}
