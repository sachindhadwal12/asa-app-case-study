package com.stackroute.filter;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebFilter;
import org.springframework.web.server.WebFilterChain;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import reactor.core.publisher.Mono;

@Component
public class JwtAuthenticationFilter implements WebFilter {

    private static final Logger logger = LoggerFactory.getLogger(JwtAuthenticationFilter.class);

    @Value("${jwt.secret}")
    private String secretKey;

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {
        ServerHttpRequest request = exchange.getRequest();
        logger.info("Incoming request: {}", request.getURI());

        List<String> openApiEndpoints = List.of("/api/auth/login", "/api/user/register");

        if (openApiEndpoints.stream().anyMatch(uri -> request.getURI().getPath().startsWith(uri))) {
            return chain.filter(exchange); // Skip authentication for open API endpoints
        }

        // Secured endpoint detected
        logger.info("Secured endpoint detected");
        if (!request.getHeaders().containsKey("Authorization")) {
            logger.warn("Missing Authorization header");
            return unauthorized(exchange);
        }

        String authorizationHeader = request.getHeaders().getOrEmpty("Authorization").get(0);
        logger.info("Authorization header: {}", authorizationHeader);
        if (!authorizationHeader.startsWith("Bearer ")) {
            logger.warn("Invalid Authorization header");
            return unauthorized(exchange);
        }

        String token = authorizationHeader.substring(7);
        logger.info("Token: {}", token);

        try {
            Claims claims = Jwts.parser()
                    .setSigningKey(secretKey)
                    .parseClaimsJws(token)
                    .getBody();
            logger.info("Parsed claims: {}", claims);

            // Add the userId to the request header for downstream processing
            exchange.getRequest().mutate().header("userId", claims.getSubject()).build();
        } catch (Exception e) {
            logger.error("Token validation failed", e);
            return unauthorized(exchange);
        }

        return chain.filter(exchange);
    }

    private Mono<Void> unauthorized(ServerWebExchange exchange) {
        logger.warn("Unauthorized access attempted");
        exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
        return exchange.getResponse().setComplete();
    }
}