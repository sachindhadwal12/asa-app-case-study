package com.stackroute.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.stackroute.model.Wishlist;
import com.stackroute.service.WishlistService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/wishlist")
public class WishlistController {

	@Autowired
    private WishlistService wishlistService;

    @PostMapping
    public ResponseEntity<?>  addApod(@Valid @RequestBody Wishlist apod) {
    	try {
    		Wishlist savedApod = wishlistService.addApod(apod);
            return ResponseEntity.ok(savedApod);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    @GetMapping
    public ResponseEntity<?>  getWislists() {
    	try {
    		List<Wishlist> apods = wishlistService.getApods();
            return ResponseEntity.ok(apods);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Unable to fetch wislist!");
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteApod(@PathVariable("id") String id) {
    	try {
    		Wishlist apod = wishlistService.deleteApod(id);
            return ResponseEntity.ok(apod);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}