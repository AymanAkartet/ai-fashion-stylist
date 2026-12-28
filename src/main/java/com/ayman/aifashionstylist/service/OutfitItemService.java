
package com.ayman.aifashionstylist.service;

import com.ayman.aifashionstylist.dto.OutfitItemApiResponse;
import com.ayman.aifashionstylist.entity.ClothingItem;
import com.ayman.aifashionstylist.entity.Outfit;
import com.ayman.aifashionstylist.entity.OutfitItem;
import com.ayman.aifashionstylist.repository.ClothingItemRepository;
import com.ayman.aifashionstylist.repository.OutfitItemRepository;
import com.ayman.aifashionstylist.repository.OutfitRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@Transactional
public class OutfitItemService {

    private final OutfitItemRepository outfitItemRepository;
    private final OutfitRepository outfitRepository;
    private final ClothingItemRepository clothingItemRepository;

    public OutfitItemService(
            OutfitItemRepository outfitItemRepository,
            OutfitRepository outfitRepository,
            ClothingItemRepository clothingItemRepository) {
        this.outfitItemRepository = outfitItemRepository;
        this.outfitRepository = outfitRepository;
        this.clothingItemRepository = clothingItemRepository;
    }

    public OutfitItemApiResponse addItem(
            Long outfitId, Long clothingItemId, Long userId) {


        System.out.println("userId = " + userId);

        Outfit outfit = outfitRepository
                .findByIdAndUserId(outfitId, userId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Outfit not found."
                ));

        ClothingItem clothingItem = clothingItemRepository
                .findByIdAndUserId(clothingItemId, userId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Clothing item not found."
                ));

        if (outfitItemRepository.existsByOutfitIdAndClothingItemId(
                outfitId, clothingItemId)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "This clothing item is already in the outfit."
            );
        }

        OutfitItem outfitItem = new OutfitItem();
        outfitItem.setOutfit(outfit);
        outfitItem.setClothingItem(clothingItem);

        return toResponse(outfitItemRepository.save(outfitItem));
    }

    @Transactional(readOnly = true)
    public List<OutfitItemApiResponse> getOutfitItems(
            Long outfitId, Long userId) {

        outfitRepository.findByIdAndUserId(outfitId, userId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Outfit not found."
                ));

        return outfitItemRepository.findByOutfitId(outfitId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public void removeItem(
            Long outfitId, Long clothingItemId, Long userId) {

        outfitRepository.findByIdAndUserId(outfitId, userId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Outfit not found."
                ));

        OutfitItem outfitItem = outfitItemRepository
                .findByOutfitId(outfitId)
                .stream()
                .filter(item -> item.getClothingItem()
                        .getId().equals(clothingItemId))
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Outfit item not found."
                ));

        outfitItemRepository.delete(outfitItem);
    }

    private OutfitItemApiResponse toResponse(OutfitItem item) {
        ClothingItem clothingItem = item.getClothingItem();

        return new OutfitItemApiResponse(
                item.getId(),
                item.getOutfit().getId(),
                clothingItem.getId(),
                clothingItem.getName(),
                clothingItem.getColor(),
                clothingItem.getImageUrl()
        );
    }
}
