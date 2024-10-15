package com.stackroute.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.stackroute.exception.AppException;
import com.stackroute.model.Wishlist;
import com.stackroute.repository.WishlistRepository;

@Service
public class WishlistService {

    @Autowired
	private WishlistRepository wishlistRepository;

    public Wishlist addApod(Wishlist apod) {
    	try {
            if (wishlistRepository.findByUrlAndUserId(apod.getUrl(), apod.getUserId()).isPresent()) {
                throw new AppException(HttpStatus.CONFLICT, "APOD already exists");
            }
            return wishlistRepository.save(apod);
        } catch (AppException e) {
	        throw e;
	    } catch (Exception ex) {
            throw new AppException(HttpStatus.INTERNAL_SERVER_ERROR, "Error while adding APOD to wishlist: " + ex.getMessage());
        }
    }

	public List<Wishlist> getApods(String userId) {
		try {
			List<Wishlist> wishlists = wishlistRepository.findByUserId(userId);
			if (null != wishlists && wishlists.size() > 0)
				return wishlists;
			else
				throw new AppException(HttpStatus.NOT_FOUND, "No APOD in wishlist");
        } catch (AppException e) {
	        throw e;
	    } catch (Exception ex) {
            throw new AppException(HttpStatus.INTERNAL_SERVER_ERROR, "Error while fetching wishlist: " + ex.getMessage());
        }
	}

	public Wishlist deleteApod(String id, String userId) {
		try {
			Optional<Wishlist> apod = wishlistRepository.findByIdAndUserId(id, userId);
            if (!apod.isPresent()) {
                throw new AppException(HttpStatus.NOT_FOUND, "No APOD with given id");
            }
            wishlistRepository.deleteById(id);
            return apod.get();
        } catch (AppException e) {
	        throw e;
	    } catch (Exception ex) {
            throw new AppException(HttpStatus.INTERNAL_SERVER_ERROR, "Error while deleting apod from wishlist: " + ex.getMessage());
        }
	}
}
