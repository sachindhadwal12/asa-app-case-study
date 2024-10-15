package com.stackroute.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.stackroute.model.Wishlist;

public interface WishlistRepository extends MongoRepository<Wishlist, String> {
	
	Optional<Wishlist> findByUrlAndUserId(String url, String userId);
	Optional<Wishlist> findByIdAndUserId(String id, String userId);
	List<Wishlist> findByUserId(String userId);

}