package com.karate.karateclub.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.karate.karateclub.entity.User;
import com.karate.karateclub.service.AuthService;
import com.karate.karateclub.dto.LoginResponse;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User user) {

        User dbUser = authService.login(
                user.getUsername(),
                user.getPassword()
        );
        
        

        if (dbUser == null) {
            return ResponseEntity
                    .status(401)
                    .body("Invalid username or password");
        }

        LoginResponse response = new LoginResponse(
                "Login successful",
                dbUser.getRole()
        );

        return ResponseEntity.ok(response);
    }
}
