package com.cts.adoptionanalyzer.userapp.config;


import com.cts.adoptionanalyzer.userapp.client.AuthInterceptor;
import feign.RequestInterceptor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FeignConfigWithInterceptor {

    @Bean
    public RequestInterceptor authInterceptor() {
        return new AuthInterceptor();
    }

}
