
package com.ayman.aifashionstylist.controller;

import com.ayman.aifashionstylist.dto.ClothingItemApiResponse;
import com.ayman.aifashionstylist.service.ClothingItemService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clothing-items")
public class ClothingItemController {

    private final ClothingItemService clothingItemService;

    public ClothingItemController(ClothingItemService clothingItemService) {
        this.clothingItemService = clothingItemService;
    }

    @PostMapping
    public ResponseEntity<ClothingItemApiResponse> createClothingItem(
            @Valid @RequestBody ClothingItemRequest request,
            @AuthenticationPrincipal Jwt jwt) {

        Long userId = ((Number) jwt.getClaim("userId")).longValue();

        ClothingItemApiResponse response =
                clothingItemService.createClothingItem(
                        request.name(),
                        request.color(),
                        request.season(),
                        request.occasion(),
                        request.imageUrl(),
                        userId,
                        request.categoryId()
                );

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<ClothingItemApiResponse>> getUserClothingItems(
            @AuthenticationPrincipal Jwt jwt) {

        Long userId = ((Number) jwt.getClaim("userId")).longValue();

        return ResponseEntity.ok(
                clothingItemService.getUserClothingItems(userId)
        );
    }

    @DeleteMapping("/{itemId}")
    public ResponseEntity<Void> deleteClothingItem(
            @PathVariable Long itemId,
            @AuthenticationPrincipal Jwt jwt) {

        Long userId = ((Number) jwt.getClaim("userId")).longValue();

        clothingItemService.deleteClothingItem(itemId, userId);

        return ResponseEntity.noContent().build();
    }

    public record ClothingItemRequest(
            @NotBlank(message = "Clothing item name is required.")
            String name,
            String color,
            String season,
            String occasion,
            String imageUrl,
            @NotNull(message = "Category ID is required.")
            Long categoryId
    ) {}
}
