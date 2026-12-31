package com.cybersoft.crm.service;

import com.cybersoft.crm.entity.Project;
import com.cybersoft.crm.entity.Status;
import com.cybersoft.crm.entity.Task;
import com.cybersoft.crm.entity.User;
import com.cybersoft.crm.repository.ProjectRepository;
import com.cybersoft.crm.repository.StatusRepository;
import com.cybersoft.crm.repository.TaskRepository;
import com.cybersoft.crm.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private StatusRepository statusRepository;

    @Autowired
    private AuthHelper authHelper;

    @Autowired
    private ProjectService projectService;

    public List<Task> getVisibleTasks() {
        User current = authHelper.currentUser();
        if (current == null) {
            return List.of();
        }
        if (authHelper.isAdmin()) {
            return taskRepository.findAll();
        }
        if (authHelper.isLeader()) {
            List<Project> projects = projectRepository.findByCreator(current);
            // IN () rỗng → lỗi SQL trên PostgreSQL
            if (projects == null || projects.isEmpty()) {
                return List.of();
            }
            return taskRepository.findByProjectIn(projects);
        }
        return taskRepository.findByUser(current);
    }

    public Task getById(int id) {
        return taskRepository.findById(id).orElse(null);
    }

    public boolean canManage(Task task) {
        if (task == null) {
            return false;
        }
        if (authHelper.isAdmin()) {
            return true;
        }
        if (authHelper.isLeader() && task.getProject() != null) {
            return projectService.canManage(task.getProject());
        }
        return false;
    }

    public boolean canUpdateStatus(Task task) {
        if (task == null) {
            return false;
        }
        if (canManage(task)) {
            return true;
        }
        User current = authHelper.currentUser();
        return current != null && task.getUser() != null
                && task.getUser().getId() == current.getId();
    }

    public Task saveTask(Task task, Integer projectId, Integer userId, Integer statusId) {
        if (projectId != null) {
            Project project = projectRepository.findById(projectId).orElse(null);
            task.setProject(project);
        }
        if (userId != null) {
            User user = userRepository.findById(userId).orElse(null);
            task.setUser(user);
        }
        if (statusId != null) {
            Status status = statusRepository.findById(statusId).orElse(null);
            task.setStatus(status);
        } else if (task.getStatus() == null) {
            statusRepository.findByName("Chưa bắt đầu").ifPresent(task::setStatus);
        }

        if (task.getProject() == null) {
            return null;
        }

        if (task.getId() > 0) {
            Task existing = taskRepository.findById(task.getId()).orElse(null);
            if (existing == null || !canManage(existing)) {
                return existing;
            }
        } else if (!projectService.canManage(task.getProject())) {
            return null;
        }

        return taskRepository.save(task);
    }

    public Task updateStatus(int taskId, int statusId) {
        Task task = getById(taskId);
        if (task == null || !canUpdateStatus(task)) {
            return null;
        }
        Status status = statusRepository.findById(statusId).orElse(null);
        if (status == null) {
            return null;
        }
        task.setStatus(status);
        return taskRepository.save(task);
    }

    public void deleteTask(int id) {
        Task task = getById(id);
        if (canManage(task)) {
            taskRepository.deleteById(id);
        }
    }

    public List<Status> getAllStatuses() {
        return statusRepository.findAll();
    }
}
