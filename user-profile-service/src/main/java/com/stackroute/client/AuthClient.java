package com.stackroute.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.stackroute.dto.UserAuth;

@FeignClient(name = "authentication-service")
public interface AuthClient {

    @PostMapping("/api/auth/register")
    void registerUser(@RequestBody UserAuth registerRequest);

}
