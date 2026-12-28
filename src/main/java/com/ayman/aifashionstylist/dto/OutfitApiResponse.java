package com.ayman.aifashionstylist.dto;

import java.time.LocalDateTime;

public record OutfitApiResponse(
        Long id,
        String name,
        String description,
        String occasion,
        String season,
        LocalDateTime createdAt,
        Long userId
) {
}