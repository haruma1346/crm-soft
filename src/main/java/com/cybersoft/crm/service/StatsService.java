package com.cybersoft.crm.service;

import com.cybersoft.crm.dto.TaskStats;
import com.cybersoft.crm.entity.Project;
import com.cybersoft.crm.entity.User;
import com.cybersoft.crm.repository.ProjectRepository;
import com.cybersoft.crm.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StatsService {

    private static final String NOT_STARTED = "Chưa bắt đầu";
    private static final String IN_PROGRESS = "Đang thực hiện";
    private static final String COMPLETED = "Đã hoàn thành";

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private AuthHelper authHelper;

    public TaskStats statsForCurrentUser() {
        User current = authHelper.currentUser();
        if (current == null) {
            return new TaskStats();
        }
        if (authHelper.isAdmin()) {
            return globalStats();
        }
        if (authHelper.isLeader()) {
            List<Project> projects = projectRepository.findByCreator(current);
            return statsForProjects(projects);
        }
        return statsForUser(current);
    }

    public TaskStats globalStats() {
        long total = taskRepository.count();
        return new TaskStats(
                total,
                taskRepository.countByStatus_Name(NOT_STARTED),
                taskRepository.countByStatus_Name(IN_PROGRESS),
                taskRepository.countByStatus_Name(COMPLETED)
        );
    }

    public TaskStats statsForUser(User user) {
        if (user == null) {
            return new TaskStats();
        }
        long total = taskRepository.countByUser(user);
        return new TaskStats(
                total,
                taskRepository.countByUserAndStatus_Name(user, NOT_STARTED),
                taskRepository.countByUserAndStatus_Name(user, IN_PROGRESS),
                taskRepository.countByUserAndStatus_Name(user, COMPLETED)
        );
    }

    public TaskStats statsForProject(Project project) {
        long total = taskRepository.countByProject(project);
        return new TaskStats(
                total,
                taskRepository.countByProjectAndStatus_Name(project, NOT_STARTED),
                taskRepository.countByProjectAndStatus_Name(project, IN_PROGRESS),
                taskRepository.countByProjectAndStatus_Name(project, COMPLETED)
        );
    }

    public TaskStats statsForProjects(List<Project> projects) {
        if (projects == null || projects.isEmpty()) {
            return new TaskStats();
        }
        // Tránh IN () rỗng (đã check empty ở trên)
        long total = taskRepository.countByProjectIn(projects);
        return new TaskStats(
                total,
                taskRepository.countByProjectInAndStatus_Name(projects, NOT_STARTED),
                taskRepository.countByProjectInAndStatus_Name(projects, IN_PROGRESS),
                taskRepository.countByProjectInAndStatus_Name(projects, COMPLETED)
        );
    }
}
