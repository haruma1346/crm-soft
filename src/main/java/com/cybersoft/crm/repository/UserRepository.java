package com.cybersoft.crm.repository;

import com.cybersoft.crm.entity.Role;
import com.cybersoft.crm.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
    Optional<User> findByEmail(String email);
    List<User> findByRole(Role role);
    List<User> findByRole_Name(String roleName);
}
