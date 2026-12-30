package com.cybersoft.crm.controller;

import com.cybersoft.crm.entity.Task;
import com.cybersoft.crm.service.AuthHelper;
import com.cybersoft.crm.service.ProjectService;
import com.cybersoft.crm.service.TaskService;
import com.cybersoft.crm.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
@RequestMapping("/tasks")
public class TaskController {

    @Autowired
    private TaskService taskService;

    @Autowired
    private ProjectService projectService;

    @Autowired
    private UserService userService;

    @Autowired
    private AuthHelper authHelper;

    @GetMapping("")
    public String list(Model model) {
        model.addAttribute("tasks", taskService.getVisibleTasks());
        model.addAttribute("statuses", taskService.getAllStatuses());
        model.addAttribute("currentUser", authHelper.currentUser());
        model.addAttribute("pageTitle", "Quản lý công việc");
        model.addAttribute("activeMenu", "tasks");
        model.addAttribute("canManage", authHelper.isAdmin() || authHelper.isLeader());
        return "task/list";
    }

    @GetMapping("/add")
    public String add(Model model) {
        model.addAttribute("task", new Task());
        model.addAttribute("projects", projectService.getVisibleProjects());
        model.addAttribute("users", userService.getMembers());
        model.addAttribute("statuses", taskService.getAllStatuses());
        model.addAttribute("currentUser", authHelper.currentUser());
        model.addAttribute("pageTitle", "Thêm công việc");
        model.addAttribute("activeMenu", "tasks");
        return "task/form";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable int id, Model model) {
        Task task = taskService.getById(id);
        if (task == null || !taskService.canManage(task)) {
            return "redirect:/tasks";
        }
        model.addAttribute("task", task);
        model.addAttribute("projects", projectService.getVisibleProjects());
        model.addAttribute("users", userService.getMembers());
        model.addAttribute("statuses", taskService.getAllStatuses());
        model.addAttribute("currentUser", authHelper.currentUser());
        model.addAttribute("pageTitle", "Sửa công việc");
        model.addAttribute("activeMenu", "tasks");
        return "task/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Task task,
                       @RequestParam(required = false) Integer projectId,
                       @RequestParam(required = false) Integer userId,
                       @RequestParam(required = false) Integer statusId,
                       @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
                       @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        task.setStartDate(startDate);
        task.setEndDate(endDate);
        taskService.saveTask(task, projectId, userId, statusId);
        return "redirect:/tasks";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable int id) {
        taskService.deleteTask(id);
        return "redirect:/tasks";
    }

    @PostMapping("/{id}/status")
    public String updateStatus(@PathVariable int id, @RequestParam int statusId) {
        taskService.updateStatus(id, statusId);
        return "redirect:/tasks";
    }
}
