package com.stackroute.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.stackroute.model.Wishlist;
import com.stackroute.repository.WishlistRepository;

@Service
public class WishlistService {

    @Autowired
	private WishlistRepository wishlistRepository;

    public Wishlist addApod(Wishlist apod) throws Exception {
    	try {
            if (wishlistRepository.findByUrl(apod.getUrl()).isPresent()) {
                throw new Exception("APOD already exists.");
            }
            return wishlistRepository.save(apod);
        } catch (Exception ex) {
            throw new Exception("Error while adding apod to wishlist: " + ex.getMessage());
        }
    }

	public List<Wishlist> getApods() throws Exception {
		try {
            return wishlistRepository.findAll();
        } catch (Exception ex) {
            throw new Exception("Error while fetching wishlist: " + ex.getMessage());
        }
	}

	public Wishlist deleteApod(String id) throws Exception {
		try {
			Optional<Wishlist> apod = wishlistRepository.findById(id);
            if (!apod.isPresent()) {
            	//System.out.println("APOD " + apod.get());
                throw new Exception("No APOD with given id.");
            }
            wishlistRepository.deleteById(id);
            return apod.get();
        } catch (Exception ex) {
            throw new Exception("Error while deleting apod from wishlist: " + ex.getMessage());
        }
	}
}
