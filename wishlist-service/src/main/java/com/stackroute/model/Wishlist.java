package com.stackroute.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
@Document(collection = "apod_wishlist")
public class Wishlist {

    @Id
    private String id;
    private String date;
    private String explanation;
    private String hdurl;
    private String media_type;
    private String service_version;
    private String title;
    @NotBlank(message = "Url is mandatory")
    @Indexed(unique = true)
    private String url;
    private String userId;

}
