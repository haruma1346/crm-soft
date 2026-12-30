package com.cybersoft.crm.repository;

import com.cybersoft.crm.entity.Project;
import com.cybersoft.crm.entity.Task;
import com.cybersoft.crm.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Integer> {
    List<Task> findByUser(User user);
    List<Task> findByProject(Project project);
    List<Task> findByProjectIn(List<Project> projects);
    long countByStatus_Name(String statusName);
    long countByUserAndStatus_Name(User user, String statusName);
    long countByProjectAndStatus_Name(Project project, String statusName);
    long countByProjectInAndStatus_Name(List<Project> projects, String statusName);
    long countByUser(User user);
    long countByProject(Project project);
    long countByProjectIn(List<Project> projects);
}
