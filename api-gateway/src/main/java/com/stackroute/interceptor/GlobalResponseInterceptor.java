package com.stackroute.interceptor;
import org.springframework.cloud.gateway.support.ServerWebExchangeUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebFilter;
import org.springframework.web.server.WebFilterChain;

import com.stackroute.response.ApiResponse;

import reactor.core.publisher.Mono;

@Component
public class GlobalResponseInterceptor implements WebFilter {

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {
//        ServerHttpRequest request = (ServerHttpRequest) exchange.getRequest();
        return chain.filter(exchange)
                .doOnNext(response -> {
                    Object responseBody = exchange.getAttribute(ServerWebExchangeUtils.CLIENT_RESPONSE_ATTR);
                    ApiResponse apiResponse = new ApiResponse();
                    apiResponse.setMessage("OK");
                    apiResponse.setStatus(HttpStatus.OK);
                    apiResponse.setData(responseBody);
                    exchange.getAttributes().put(ServerWebExchangeUtils.CLIENT_RESPONSE_ATTR, apiResponse);
                });
    }
}