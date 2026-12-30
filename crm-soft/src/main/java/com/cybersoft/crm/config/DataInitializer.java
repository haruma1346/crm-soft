package com.cybersoft.crm.config;

import com.cybersoft.crm.entity.Role;
import com.cybersoft.crm.entity.Status;
import com.cybersoft.crm.entity.User;
import com.cybersoft.crm.repository.RoleRepository;
import com.cybersoft.crm.repository.StatusRepository;
import com.cybersoft.crm.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initData(RoleRepository roleRepository,
                               StatusRepository statusRepository,
                               UserRepository userRepository,
                               PasswordEncoder passwordEncoder) {
        return args -> {
            Role adminRole = ensureRole(roleRepository, "ROLE_ADMIN", "Quản trị hệ thống");
            Role leaderRole = ensureRole(roleRepository, "ROLE_LEADER", "Quản lý dự án");
            Role memberRole = ensureRole(roleRepository, "ROLE_MEMBER", "Nhân viên");

            ensureStatus(statusRepository, "Chưa bắt đầu");
            ensureStatus(statusRepository, "Đang thực hiện");
            ensureStatus(statusRepository, "Đã hoàn thành");

            ensureUser(userRepository, passwordEncoder, "admin@gmail.com", "123456",
                    "System Admin", "Hà Nội", "0900000001", adminRole);
            ensureUser(userRepository, passwordEncoder, "leader@gmail.com", "123456",
                    "Project Leader", "Hà Nội", "0900000002", leaderRole);
            ensureUser(userRepository, passwordEncoder, "member@gmail.com", "123456",
                    "Team Member", "Hà Nội", "0900000003", memberRole);
        };
    }

    private Role ensureRole(RoleRepository repo, String name, String description) {
        return repo.findByName(name).orElseGet(() -> {
            Role role = new Role();
            role.setName(name);
            role.setDescription(description);
            return repo.save(role);
        });
    }

    private void ensureStatus(StatusRepository repo, String name) {
        if (repo.findByName(name).isEmpty()) {
            Status status = new Status();
            status.setName(name);
            repo.save(status);
        }
    }

    private void ensureUser(UserRepository repo, PasswordEncoder encoder,
                            String email, String rawPassword, String fullname,
                            String address, String phone, Role role) {
        if (repo.findByEmail(email).isEmpty()) {
            User user = new User();
            user.setEmail(email);
            user.setPassword(encoder.encode(rawPassword));
            user.setFullname(fullname);
            user.setAddress(address);
            user.setPhone(phone);
            user.setRole(role);
            repo.save(user);
        }
    }
}
