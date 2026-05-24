package com.trackmint.trackmint.service;

import com.trackmint.trackmint.entity.User;
import com.trackmint.trackmint.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // Register User
    public User registerUser(User user) {
        return userRepository.save(user);
    }

    // Login User
    public User loginUser(String email, String password) {

    User user = userRepository.findByEmail(email);

    if(user != null && user.getPassword().equals(password)){
        return user;
    }

    return null; // ❗ VERY IMPORTANT
}
}
