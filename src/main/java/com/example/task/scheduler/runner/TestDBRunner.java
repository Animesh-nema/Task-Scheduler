package com.example.task.scheduler.runner;

import com.example.task.scheduler.entity.User;
import com.example.task.scheduler.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class TestDBRunner implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Override
    public void run(String... args) throws Exception {
        // Save a user
        // User user = new User();
        // user.setUsername("testuser");
        // userRepository.save(user);

        // Fetch users
        userRepository.findAll().forEach(u -> System.out.println("User: " + u.getUsername()));
    }
}
