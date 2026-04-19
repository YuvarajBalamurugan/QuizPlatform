package com.quiz.quizsystem.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.quiz.quizsystem.enums.Role;
import com.quiz.quizsystem.model.User;
import com.quiz.quizsystem.repository.UserRepository;

import jakarta.annotation.PostConstruct;

@Component
public class DataInitializer {

    @Autowired
    private UserRepository userRepository;

    @PostConstruct
    public void createDefaultAdmin() {

        User adminOpt =
                userRepository.findByUsername("Admin123");

        if(adminOpt==null) {

            User admin = new User();
            admin.setUsername("Admin123");
            admin.setPassword("Admin@123");
            admin.setRole(Role.ADMIN);
            admin.setSecretQuestion("Favourite Sport");
            admin.setSecretAnswer("Cricket");

            userRepository.save(admin);
        }
    }
}