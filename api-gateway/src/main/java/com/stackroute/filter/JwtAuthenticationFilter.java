package com.stackroute.filter;

import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebFilter;
import org.springframework.web.server.WebFilterChain;

import com.fasterxml.jackson.databind.ObjectMapper;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureException;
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

        // Allow unauthenticated access for open endpoints
        if (openApiEndpoints.stream().anyMatch(uri -> request.getURI().getPath().startsWith(uri))) {
            return chain.filter(exchange);
        }

        // Secured endpoint detected
        logger.info("Secured endpoint detected");

        // Check for Authorization header
        if (!request.getHeaders().containsKey("Authorization")) {
            logger.warn("Missing Authorization header");
            return handleUnauthorized(exchange, "Unauthorized access attempted");
        }

        String authorizationHeader = request.getHeaders().getOrEmpty("Authorization").get(0);
        logger.info("Authorization header: {}", authorizationHeader);

        if (!authorizationHeader.startsWith("Bearer ")) {
            logger.warn("Invalid Authorization header");
            return handleUnauthorized(exchange, "Unauthorized access attempted");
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
            //logger.info("UserId {}", claims.getSubject());
            exchange.getRequest().mutate().header("userId", claims.getSubject()).build();
        } catch (ExpiredJwtException e) {
            return handleUnauthorized(exchange, "Token expired");
        } catch (SignatureException e) {
            return handleUnauthorized(exchange, "Unauthorized access attempted");
        } catch (Exception e) {
            return handleUnauthorized(exchange, "Token validation failed");
        }

        return chain.filter(exchange);
    }

    private Mono<Void> handleUnauthorized(ServerWebExchange exchange, String message) {
        ServerHttpResponse response = exchange.getResponse();
        response.setStatusCode("Token expired".equalsIgnoreCase(message) ? HttpStatus.FORBIDDEN : HttpStatus.UNAUTHORIZED);
        response.getHeaders().setContentType(MediaType.APPLICATION_JSON);

        // Prepare the expected response body
        Map<String, Object> responseBody = new HashMap<>();
        responseBody.put("data", null);
        responseBody.put("message", message);
        responseBody.put("status", response.getStatusCode().value());

        // Serialize the response body as JSON
        ObjectMapper objectMapper = new ObjectMapper();
        byte[] bytes;
        try {
            bytes = objectMapper.writeValueAsBytes(responseBody);
        } catch (Exception e) {
            logger.error("Error serializing response body", e);
            bytes = "{\"data\":null,\"message\":\"Unable to process request\",\"status\":500}".getBytes(StandardCharsets.UTF_8);
        }

        // Write the response body
        DataBuffer buffer = response.bufferFactory().wrap(bytes);
        return response.writeWith(Mono.just(buffer));
    }

}
