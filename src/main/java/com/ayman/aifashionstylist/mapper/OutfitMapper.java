package com.ayman.aifashionstylist.mapper;

import com.ayman.aifashionstylist.dto.OutfitResponse;
import com.ayman.aifashionstylist.entity.Outfit;

public class OutfitMapper {

    private OutfitMapper() {
    }

    public static OutfitResponse toResponse(Outfit outfit) {

        if (outfit == null) {
            return null;
        }

        return new OutfitResponse(
                outfit.getId(),
                outfit.getName(),
                outfit.getDescription(),
                outfit.getOccasion(),
                outfit.getSeason(),
                outfit.getUser().getId(),
                outfit.getCreatedAt()
        );
    }
}