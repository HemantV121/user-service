package com.cts.adoptionanalyzer.userapp.client;

import com.cts.adoptionanalyzer.userapp.dto.BookmarkDTO;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;


@FeignClient(name = "bookmark-service",url = "http://localhost:9966")
public interface BookmarkServiceFeignClient {

    Logger log = LoggerFactory.getLogger(BookmarkServiceFeignClient.class);
    @CircuitBreaker(name = "bookmark-service", fallbackMethod = "getBookmarkByUserIdFallback")
    @GetMapping("/api/v1/bookmark/{userId}")
    List<BookmarkDTO> getBookmarkByUserId(@PathVariable String userId);

    default List<BookmarkDTO> getBookmarkByUserIdFallback(String userId, Exception ex){
        log.warn("Fallback method called");
        log.error(ex.getMessage());
        return List.of();
    }
}
