package com.ayman.aifashionstylist.mapper;

import com.ayman.aifashionstylist.dto.ClothingItemApiResponse;
import com.ayman.aifashionstylist.entity.ClothingItem;

public class ClothingItemMapper {

    private ClothingItemMapper() {
    }

    public static ClothingItemApiResponse toResponse(ClothingItem item) {

        if (item == null) {
            return null;
        }

        return new ClothingItemApiResponse(
                item.getId(),
                item.getName(),
                item.getColor(),
                item.getSeason(),
                item.getOccasion(),
                item.getImageUrl(),
                item.getCategory().getId(),
                item.getCategory().getName(),
                item.getUser().getId()
        );
    }
}