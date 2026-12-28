package com.ayman.aifashionstylist.repository;

import com.ayman.aifashionstylist.entity.OutfitItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OutfitItemRepository
        extends JpaRepository<OutfitItem, Long> {

    List<OutfitItem> findByOutfitId(Long outfitId);

    boolean existsByOutfitIdAndClothingItemId(
            Long outfitId,
            Long clothingItemId
    );
}