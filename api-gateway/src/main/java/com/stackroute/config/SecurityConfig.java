package com.stackroute.config;

import java.util.Arrays;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.SecurityWebFiltersOrder;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.reactive.CorsWebFilter;
import org.springframework.web.cors.reactive.UrlBasedCorsConfigurationSource;

import com.stackroute.filter.JwtAuthenticationFilter;

@Configuration
@EnableWebFluxSecurity
public class SecurityConfig {

    @Autowired
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    @Bean
    CorsConfiguration corsConfiguration() {
        CorsConfiguration corsConfig = new CorsConfiguration();
        corsConfig.setAllowedOrigins(Arrays.asList("http://localhost:3000")); // Frontend URL
        corsConfig.setAllowCredentials(true); // Allow credentials (cookies, headers)
        corsConfig.addAllowedMethod("*"); // Allow all methods
        corsConfig.addAllowedHeader("*"); // Allow all headers
        corsConfig.addExposedHeader("Authorization"); // Expose needed headers
        corsConfig.addExposedHeader("Content-Type");

        return corsConfig;
    }

    @Bean
    CorsWebFilter corsWebFilter() {
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", corsConfiguration());

        return new CorsWebFilter(source);
    }

    @Bean
    SecurityWebFilterChain securityWebFilterChain(ServerHttpSecurity http) {
        http
            .csrf(csrf -> csrf.disable())
            .cors(corsSpec -> corsSpec.configurationSource(request -> corsConfiguration())) // Use CORS configuration in Spring Security
            .authorizeExchange(exchange -> exchange
                .pathMatchers("/api/auth/login", "/api/user/register", "/api/apod/**", "/api/wishlist/**").permitAll() // Allow unauthenticated access
                .anyExchange().authenticated() // Authenticate other requests
            )
            .addFilterBefore(corsWebFilter(), SecurityWebFiltersOrder.FIRST) // Apply CORS filter before anything else
            .addFilterBefore(jwtAuthenticationFilter, SecurityWebFiltersOrder.AUTHENTICATION); // Apply JWT filter

        return http.build();
    }
}
