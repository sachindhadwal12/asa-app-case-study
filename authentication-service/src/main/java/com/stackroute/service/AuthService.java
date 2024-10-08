package com.stackroute.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.stackroute.exception.AppException;
import com.stackroute.model.UserAuth;
import com.stackroute.repository.UserRepository;
import com.stackroute.security.JwtTokenUtil;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtTokenUtil jwtTokenUtil;

    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    /*public String registerUser(UserAuth user) throws Exception {
        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            throw new Exception("Email already exists.");
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        System.out.println("In Debug service 4 " + user.toString());
        userRepository.save(user);
        return "User registered successfully!";
    }*/
    
    public String registerUser(UserAuth user) throws Exception {
        try {
            if (userRepository.findByEmail(user.getEmail()).isPresent()) {
                throw new AppException(HttpStatus.CONFLICT, "Email already exists");
            }
            user.setPassword(passwordEncoder.encode(user.getPassword()));
            userRepository.save(user);
            return "User registered successfully!";
        } catch (AppException e) {
	        throw e; // Re-throw the AppException to preserve the original status code
	    } catch (Exception ex) {
            //throw new Exception("Error registering user: " + ex.getMessage());
            throw new AppException(HttpStatus.INTERNAL_SERVER_ERROR, "Error while registering user: " + ex.getMessage());
        }
    }

    public String loginUser(String email, String password) throws Exception {
        Optional<UserAuth> userOptional = userRepository.findByEmail(email);

        if (userOptional.isPresent()) {
            UserAuth user = userOptional.get();
            if (passwordEncoder.matches(password, user.getPassword())) {
                return jwtTokenUtil.generateToken(email);
            } else {
                throw new AppException(HttpStatus.NOT_FOUND, "Invalid Credentials");
            }
        } else {
            throw new AppException(HttpStatus.NOT_FOUND, "User not found");
        }
    }
}