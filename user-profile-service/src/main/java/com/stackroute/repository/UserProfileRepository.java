package com.stackroute.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.stackroute.model.UserProfile;

public interface UserProfileRepository extends MongoRepository<UserProfile, String> {
	
	Optional<UserProfile> findByEmail(String email);

}