package com.cybersoft.crm.repository;

import com.cybersoft.crm.entity.Project;
import com.cybersoft.crm.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Integer> {
    List<Project> findByCreator(User creator);

    @Query("SELECT DISTINCT p FROM Project p LEFT JOIN p.members m WHERE p.creator = :user OR m = :user")
    List<Project> findProjectsRelatedToUser(@Param("user") User user);
}
