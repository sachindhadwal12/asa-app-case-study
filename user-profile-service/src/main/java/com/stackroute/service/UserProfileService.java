package com.stackroute.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.stackroute.client.AuthClient;
import com.stackroute.dto.UserAuth;
import com.stackroute.model.UserProfile;
import com.stackroute.repository.UserProfileRepository;

@Service
public class UserProfileService {

//    private final UserProfileRepository userProfileRepository;
//    private final AuthClient authClient;
//
//    @Autowired
//    public UserProfileService(UserProfileRepository userProfileRepository, AuthClient authClient) {
//        this.userProfileRepository = userProfileRepository;
//        this.authClient = authClient;
//    }
	@Autowired
	private UserProfileRepository userProfileRepository;
	@Autowired
	private AuthClient authClient;

    public UserProfile registerUser(UserProfile userProfile) throws Exception {
    	try {
            if (userProfileRepository.findByEmail(userProfile.getEmail()).isPresent()) {
                throw new Exception("Email already exists.");
            }
            authClient.registerUser(UserAuth.builder().email(userProfile.getEmail()).password(userProfile.getPassword()).build());
            userProfile = userProfileRepository.save(userProfile);
            userProfile.setPassword(null);
            return userProfile;
        } catch (Exception ex) {
        	System.out.println("Error registering user: " + ex);
            throw new Exception("Error registering user: " + ex.getMessage());
        }
    }
}
