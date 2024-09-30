package com.stackroute.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.stackroute.model.UserAuth;
import com.stackroute.service.AuthService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@RequestBody UserAuth user) {
        String response;
		try {
			System.out.println("In Debug service " + user.toString());
			response = authService.registerUser(user);
			return ResponseEntity.ok(response);
		} catch (Exception e) {
			System.out.println("In catch service " + user.toString());
			return ResponseEntity.status(401).body(e.getMessage());
		}
    }

    @PostMapping("/login")
    public ResponseEntity<String> loginUser(@RequestBody UserAuth loginRequest) {
        try {
            String jwtToken = authService.loginUser(loginRequest.getEmail(), loginRequest.getPassword());
            return ResponseEntity.ok("JWT Token: " + jwtToken);
        } catch (Exception e) {
            return ResponseEntity.status(401).body(e.getMessage());
        }
    }
}
