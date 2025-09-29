package com.cts.adoptionanalyzer.userapp.dto;


import java.time.LocalDateTime;

public record BookmarkDTO(
        String id,
        String userId,
        String jobId,
        String notes,
        LocalDateTime createdDate

){}
