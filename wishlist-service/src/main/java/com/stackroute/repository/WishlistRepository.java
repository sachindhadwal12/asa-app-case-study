package com.stackroute.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.stackroute.model.Wishlist;

public interface WishlistRepository extends MongoRepository<Wishlist, String> {
	
	Optional<Wishlist> findByUrl(String url);

}