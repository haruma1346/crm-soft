package com.cybersoft.crm.service;

import com.cybersoft.crm.entity.Role;
import com.cybersoft.crm.entity.User;
import com.cybersoft.crm.repository.ProjectRepository;
import com.cybersoft.crm.repository.RoleRepository;
import com.cybersoft.crm.repository.TaskRepository;
import com.cybersoft.crm.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public List<User> getMembers() {
        return userRepository.findByRole_Name("ROLE_MEMBER");
    }

    public User getUserById(int id) {
        return userRepository.findById(id).orElse(null);
    }

    public User getByEmail(String email) {
        return userRepository.findByEmail(email).orElse(null);
    }

    public User saveUser(User user) {
        if (user.getEmail() != null) {
            userRepository.findByEmail(user.getEmail()).ifPresent(existing -> {
                if (user.getId() == 0 || existing.getId() != user.getId()) {
                    throw new IllegalArgumentException("Email đã tồn tại: " + user.getEmail());
                }
            });
        }

        if (user.getRole() != null && user.getRole().getId() > 0) {
            Role role = roleRepository.findById(user.getRole().getId()).orElse(null);
            user.setRole(role);
        }

        if (user.getPassword() != null && !user.getPassword().isBlank()
                && !isBcryptHash(user.getPassword())) {
            user.setPassword(passwordEncoder.encode(user.getPassword()));
        } else if (user.getId() > 0 && (user.getPassword() == null || user.getPassword().isBlank())) {
            // Lấy hash cũ qua query tách — tránh trường hợp entity đang gắn password=null
            String oldPassword = userRepository.findById(user.getId())
                    .map(User::getPassword)
                    .orElse(null);
            user.setPassword(oldPassword);
        }
        return userRepository.save(user);
    }

    @Transactional
    public boolean deleteUser(int id) {
        User user = getUserById(id);
        if (user == null) {
            return false;
        }
        // Không xóa nếu đang là creator project hoặc đang được gán task
        if (!projectRepository.findByCreator(user).isEmpty()) {
            return false;
        }
        if (!taskRepository.findByUser(user).isEmpty()) {
            return false;
        }
        userRepository.deleteById(id);
        return true;
    }

    private boolean isBcryptHash(String value) {
        return value.startsWith("$2a$") || value.startsWith("$2b$") || value.startsWith("$2y$");
    }
}
