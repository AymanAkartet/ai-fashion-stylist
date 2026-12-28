package com.ayman.aifashionstylist.dto;

public record ClothingItemApiResponse(
        Long id,
        String name,
        String color,
        String season,
        String occasion,
        String imageUrl,
        Long categoryId,
        String categoryName,
        Long userId
) {
}