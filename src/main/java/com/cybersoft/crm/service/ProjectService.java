package com.cybersoft.crm.service;

import com.cybersoft.crm.entity.Project;
import com.cybersoft.crm.entity.Task;
import com.cybersoft.crm.entity.User;
import com.cybersoft.crm.repository.ProjectRepository;
import com.cybersoft.crm.repository.TaskRepository;
import com.cybersoft.crm.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProjectService {

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private AuthHelper authHelper;

    public List<Project> getVisibleProjects() {
        if (authHelper.isAdmin()) {
            return projectRepository.findAll();
        }
        User current = authHelper.currentUser();
        if (current == null) {
            return List.of();
        }
        if (authHelper.isLeader()) {
            return projectRepository.findByCreator(current);
        }
        return projectRepository.findProjectsRelatedToUser(current);
    }

    public Project getById(int id) {
        return projectRepository.findById(id).orElse(null);
    }

    /** Ai được xem chi tiết dự án (tránh Member mở project không liên quan bằng URL). */
    public boolean canView(Project project) {
        if (project == null) {
            return false;
        }
        if (authHelper.isAdmin()) {
            return true;
        }
        User current = authHelper.currentUser();
        if (current == null) {
            return false;
        }
        if (project.getCreator() != null && project.getCreator().getId() == current.getId()) {
            return true;
        }
        return project.getMembers() != null
                && project.getMembers().stream().anyMatch(m -> m.getId() == current.getId());
    }

    public boolean canManage(Project project) {
        if (project == null) {
            return false;
        }
        if (authHelper.isAdmin()) {
            return true;
        }
        User current = authHelper.currentUser();
        return current != null && project.getCreator() != null
                && project.getCreator().getId() == current.getId();
    }

    public Project saveProject(Project project) {
        User current = authHelper.currentUser();
        if (current == null || !(authHelper.isAdmin() || authHelper.isLeader())) {
            return null;
        }

        if (project.getId() == 0) {
            project.setCreator(current);
        } else {
            Project existing = projectRepository.findById(project.getId()).orElse(null);
            if (existing == null || !canManage(existing)) {
                return null;
            }
            project.setCreator(existing.getCreator());
            project.setMembers(existing.getMembers());
        }
        return projectRepository.save(project);
    }

    @Transactional
    public void deleteProject(int id) {
        Project project = getById(id);
        if (!canManage(project)) {
            return;
        }
        // Xóa task thuộc project trước để tránh lỗi FK
        List<Task> tasks = taskRepository.findByProject(project);
        if (!tasks.isEmpty()) {
            taskRepository.deleteAll(tasks);
        }
        project.getMembers().clear();
        projectRepository.delete(project);
    }

    @Transactional
    public void addMember(int projectId, int userId) {
        Project project = getById(projectId);
        User user = userRepository.findById(userId).orElse(null);
        if (project != null && user != null && canManage(project)) {
            boolean exists = project.getMembers().stream().anyMatch(m -> m.getId() == userId);
            if (!exists) {
                project.getMembers().add(user);
                projectRepository.save(project);
            }
        }
    }

    @Transactional
    public void removeMember(int projectId, int userId) {
        Project project = getById(projectId);
        if (project != null && canManage(project)) {
            project.getMembers().removeIf(m -> m.getId() == userId);
            projectRepository.save(project);
        }
    }
}
