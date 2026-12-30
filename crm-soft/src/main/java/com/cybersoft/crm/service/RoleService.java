package com.cybersoft.crm.service;

import com.cybersoft.crm.entity.Role;
import com.cybersoft.crm.repository.RoleRepository;
import com.cybersoft.crm.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoleService {

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private UserRepository userRepository;

    public List<Role> getAllRoles() {
        return roleRepository.findAll();
    }

    public Role getById(int id) {
        return roleRepository.findById(id).orElse(null);
    }

    public Role save(Role role) {
        if (role.getName() != null && !role.getName().isBlank() && !role.getName().startsWith("ROLE_")) {
            role.setName("ROLE_" + role.getName().trim().toUpperCase());
        }
        return roleRepository.save(role);
    }

    public boolean delete(int id) {
        Role role = getById(id);
        if (role == null) {
            return false;
        }
        if (!userRepository.findByRole(role).isEmpty()) {
            return false;
        }
        roleRepository.deleteById(id);
        return true;
    }
}
