package com.stackroute.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.stackroute.exception.AppException;
import com.stackroute.model.UserProfile;
import com.stackroute.response.AppResponse;
import com.stackroute.service.UserProfileService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/user")
public class UserProfileController {

//    private final UserProfileService userProfileService;
//
//    public UserProfileController(UserProfileService userProfileService) {
//        this.userProfileService = userProfileService;
//    }
	@Autowired
	private UserProfileService userProfileService;

	@PostMapping("/register")
	public ResponseEntity<?> registerUser(
	        @Valid @RequestBody UserProfile userProfile) {
	    try {
	        return AppResponse.generateResponse("Successfully saved data!", HttpStatus.CREATED, userProfileService.registerUser(userProfile));
	    } catch (AppException e) {
	        throw e; // Re-throw the AppException to preserve the original status code
	    } catch (Exception e) {
	        throw new AppException(HttpStatus.INTERNAL_SERVER_ERROR, e.getMessage());
	    }
	}
}
