package com.stackroute.config;

import com.stackroute.interceptor.GlobalResponseInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.config.EnableWebFlux;
import org.springframework.web.server.WebFilter;

@Configuration
@EnableWebFlux
public class WebConfig {

    @Autowired
    private GlobalResponseInterceptor responseInterceptor;

    @Bean
    WebFilter responseFilter() {
        return responseInterceptor;
    }
}
