package com.cybersoft.crm.service;

import com.cybersoft.crm.entity.User;
import com.cybersoft.crm.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;
   
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
  
    public User saveUser(User user) {
        return userRepository.save(user);
    }
   
    public void deleteUser(int id) {
        userRepository.deleteById(id);
    }
    
    public User getUserById(int id) {
        return userRepository.findById(id).orElse(null);
    }
}