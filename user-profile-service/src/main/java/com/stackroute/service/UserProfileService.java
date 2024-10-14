package com.stackroute.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

//import com.stackroute.client.AuthClient;
import com.stackroute.dto.UserAuth;
import com.stackroute.exception.AppException;
import com.stackroute.model.UserProfile;
import com.stackroute.repository.UserProfileRepository;

@Service
public class UserProfileService {

	@Autowired
	private UserProfileRepository userProfileRepository;
	@Autowired
    private KafkaProducerService kafkaProducerService;

    public UserProfile registerUser(UserProfile userProfile) {
    	try {
            if (userProfileRepository.findByEmail(userProfile.getEmail()).isPresent()) {
                throw new AppException(HttpStatus.CONFLICT, "Email already exists");
            }
            //authClient.registerUser(UserAuth.builder().email(userProfile.getEmail()).password(userProfile.getPassword()).build());
            kafkaProducerService.registerUser(UserAuth.builder().email(userProfile.getEmail()).password(userProfile.getPassword()).build());
            userProfile = userProfileRepository.save(userProfile);
            userProfile.setPassword(null);
            return userProfile;
        } catch (AppException e) {
	        throw e; // Re-throw the AppException to preserve the original status code
	    } catch (Exception ex) {
            throw new AppException(HttpStatus.INTERNAL_SERVER_ERROR, ex.getMessage());
        }
    }
}
