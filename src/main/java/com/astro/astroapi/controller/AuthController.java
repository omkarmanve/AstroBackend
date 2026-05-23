package com.astro.astroapi.controller;

import com.astro.astroapi.entity.User;
import com.astro.astroapi.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class AuthController {

    @Autowired
    UserRepository userRepository;

    @Autowired
    PasswordEncoder passwordEncoder;

    @GetMapping("/test")
    public String test() {
        return "Backend Running";
    }

    @PostMapping("/signup")
    public User signup(@RequestBody User user){

        user.setPassword(
                passwordEncoder.encode(
                        user.getPassword()
                )
        );

        return userRepository.save(user);
    }

    @PostMapping("/login")
    public User login(@RequestBody User user){

        User existingUser =
                userRepository
                        .findByEmail(user.getEmail())
                        .orElse(null);

        if(existingUser == null){
            return null;
        }

        if(passwordEncoder.matches(
                user.getPassword(),
                existingUser.getPassword()
        )){
            return existingUser;
        }

        return null;
    }
}