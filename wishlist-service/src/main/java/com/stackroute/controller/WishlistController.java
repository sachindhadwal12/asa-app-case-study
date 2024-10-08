package com.stackroute.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.stackroute.exception.AppException;
import com.stackroute.model.Wishlist;
import com.stackroute.response.AppResponse;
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
    		//Wishlist savedApod = wishlistService.addApod(apod);
            //return ResponseEntity.ok(savedApod);
            return AppResponse.generateResponse("Successfully saved data!", HttpStatus.CREATED, wishlistService.addApod(apod));
        } catch (AppException e) {
	        throw e; // Re-throw the AppException to preserve the original status code
	    } catch (Exception e) {
            //return ResponseEntity.badRequest().body(e.getMessage());
            throw new AppException(HttpStatus.BAD_REQUEST, e.getMessage());
        }
    }
    
    @GetMapping
    public ResponseEntity<?>  getWislists() {
    	/*try {
    		List<Wishlist> apods = wishlistService.getApods();
            return ResponseEntity.ok(apods);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Unable to fetch wislist!");
        }*/
    	try {
			return AppResponse.generateResponse("Successfully retrieved data!", HttpStatus.OK, wishlistService.getApods());
		} catch (AppException e) {
	        throw e; // Re-throw the AppException to preserve the original status code
	    } catch (Exception e) {
			throw new AppException(HttpStatus.INTERNAL_SERVER_ERROR, e.getMessage());
		}
    	
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteApod(@PathVariable String id) {
    	/*try {
    		Wishlist apod = wishlistService.deleteApod(id);
            return ResponseEntity.ok(apod);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }*/
    	try {
            return AppResponse.generateResponse("Successfully deleted data!", HttpStatus.OK, wishlistService.deleteApod(id));
        } catch (AppException e) {
	        throw e; // Re-throw the AppException to preserve the original status code
	    } catch (Exception e) {
        	throw new AppException(HttpStatus.INTERNAL_SERVER_ERROR, e.getMessage());
        }
    }
}