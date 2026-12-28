package com.ayman.aifashionstylist.dto;

public record OutfitItemApiResponse(
        Long id,
        Long outfitId,
        Long clothingItemId,
        String clothingItemName,
        String color,
        String imageUrl
) {
}