package com.stackroute.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.stackroute.exception.AppException;
import com.stackroute.model.UserAuth;
import com.stackroute.response.AppResponse;
import com.stackroute.service.AuthService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody UserAuth user) {
        /*String response;
		try {
			response = authService.registerUser(user);
			return ResponseEntity.ok(response);
		} catch (Exception e) {
			return ResponseEntity.status(401).body(e.getMessage());
		}*/
    	try {
			return AppResponse.generateResponse("Successfully saved data!", HttpStatus.CREATED, authService.registerUser(user));
		} catch (AppException e) {
	        throw e; // Re-throw the AppException to preserve the original status code
	    } catch (Exception e) {
			throw new AppException(HttpStatus.BAD_REQUEST, e.getMessage());
		}
    }

    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody UserAuth loginRequest) {
        /*try {
            String jwtToken = authService.loginUser(loginRequest.getEmail(), loginRequest.getPassword());
            return ResponseEntity.ok("JWT Token: " + jwtToken);
        } catch (Exception e) {
            return ResponseEntity.status(401).body(e.getMessage());
        }*/
    	try {
			return AppResponse.generateResponse("Successfully generated token!", HttpStatus.OK, authService.loginUser(loginRequest.getEmail(), loginRequest.getPassword()));
		} catch (AppException e) {
	        throw e; // Re-throw the AppException to preserve the original status code
	    } catch (Exception e) {
			throw new AppException(HttpStatus.INTERNAL_SERVER_ERROR, "Error while generating token: " + e.getMessage());
		}
    }
}
