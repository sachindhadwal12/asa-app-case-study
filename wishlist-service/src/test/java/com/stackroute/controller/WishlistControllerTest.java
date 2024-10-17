package com.stackroute.controller;

import com.stackroute.model.Wishlist;
import com.stackroute.service.WishlistService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(WishlistController.class)
public class WishlistControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private WishlistService wishlistService;

    @Test
    public void testGetWishlists() throws Exception {
        String userId = "user123";
        Mockito.when(wishlistService.getApods(userId)).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/api/wishlist")
                .header("userId", userId)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Successfully retrieved data!"))
                .andExpect(jsonPath("$.data").isEmpty());
    }

    @Test
    public void testAddWishlist() throws Exception {
        String userId = "user123";
        Wishlist wishlist = new Wishlist();
        wishlist.setUrl("https://apod.nasa.gov/apod/image/2410/eclipse_02_1024.jpg");
        wishlist.setTitle("A cool image");

        Mockito.when(wishlistService.addApod(Mockito.any(Wishlist.class))).thenReturn(wishlist);

        mockMvc.perform(post("/api/wishlist")
                .header("userId", userId)
                .content("{ \"url\": \"https://apod.nasa.gov/apod/image/2410/eclipse_02_1024.jpg\", \"title\": \"A cool image\" }")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.message").value("Successfully saved data!"))
                .andExpect(jsonPath("$.data.url").value("https://apod.nasa.gov/apod/image/2410/eclipse_02_1024.jpg"));
    }

    @Test
    public void testDeleteWishlist() throws Exception {
        String userId = "user123";
        String apodId = "apod123";

        Mockito.when(wishlistService.deleteApod(apodId, userId)).thenReturn(new Wishlist());

        mockMvc.perform(delete("/api/wishlist/{id}", apodId)
                .header("userId", userId)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Successfully deleted data!"));
    }
}
