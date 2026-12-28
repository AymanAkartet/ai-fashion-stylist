package com.ayman.aifashionstylist.controller;

import com.ayman.aifashionstylist.dto.OutfitItemApiResponse;
import com.ayman.aifashionstylist.service.OutfitItemService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/outfits/{outfitId}/items")
public class OutfitItemController {

    private final OutfitItemService outfitItemService;

    public OutfitItemController(OutfitItemService outfitItemService) {
        this.outfitItemService = outfitItemService;
    }

    @PostMapping
    public ResponseEntity<OutfitItemApiResponse> addItem(
            @PathVariable Long outfitId,
            @Valid @RequestBody OutfitItemRequest request,
            @AuthenticationPrincipal Jwt jwt) {

        Long userId = ((Number) jwt.getClaim("userId")).longValue();

        OutfitItemApiResponse response = outfitItemService.addItem(
                outfitId,
                request.clothingItemId(),
                userId
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<OutfitItemApiResponse>> getOutfitItems(
            @PathVariable Long outfitId,
            @AuthenticationPrincipal Jwt jwt) {

        Long userId = ((Number) jwt.getClaim("userId")).longValue();

        return ResponseEntity.ok(
                outfitItemService.getOutfitItems(outfitId, userId)
        );
    }

    @DeleteMapping("/{clothingItemId}")
    public ResponseEntity<Void> removeItem(
            @PathVariable Long outfitId,
            @PathVariable Long clothingItemId,
            @AuthenticationPrincipal Jwt jwt) {

        Long userId = ((Number) jwt.getClaim("userId")).longValue();

        outfitItemService.removeItem(
                outfitId, clothingItemId, userId
        );

        return ResponseEntity.noContent().build();
    }

    public record OutfitItemRequest(
            @NotNull(message = "Clothing item ID is required.")
            Long clothingItemId
    ) {
    }
}