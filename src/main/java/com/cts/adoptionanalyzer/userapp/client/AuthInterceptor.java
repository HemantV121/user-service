package com.cts.adoptionanalyzer.userapp.client;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

@Slf4j
public class AuthInterceptor implements RequestInterceptor {
    private static final Logger log = LoggerFactory.getLogger(AuthInterceptor.class);

    public void apply(RequestTemplate requestTemplate) {
        log.info("Feign Interceptor called..");
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        log.info("Authentication: {}", authentication);
        if (authentication != null && authentication.isAuthenticated()) {
            String token = authentication.getCredentials().toString();
            log.info("Token: {}", token);
            requestTemplate.header("Authorization", "Bearer " + token);
        }
    }
}
