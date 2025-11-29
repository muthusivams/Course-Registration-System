package com.example.Course.Registration.System.service;

import com.example.Course.Registration.System.repository.UserDetailsRepository;
import com.example.Course.Registration.System.model.Users;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    BCryptPasswordEncoder passwordEncoder  = new BCryptPasswordEncoder(12);

    @Autowired
    UserDetailsRepository userDetailsRepository;

    public void addUser(Users users){
        users.setPassword(passwordEncoder.encode(users.getPassword()));
        userDetailsRepository.save(users);
    }
}
