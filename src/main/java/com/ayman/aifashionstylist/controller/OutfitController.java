package com.ayman.aifashionstylist.controller;

import com.ayman.aifashionstylist.dto.OutfitApiResponse;
import com.ayman.aifashionstylist.service.OutfitService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/outfits")
public class OutfitController {

    private final OutfitService outfitService;

    public OutfitController(OutfitService outfitService) {
        this.outfitService = outfitService;
    }

    @PostMapping
    public ResponseEntity<OutfitApiResponse> createOutfit(
            @Valid @RequestBody OutfitRequest request,
            @AuthenticationPrincipal Jwt jwt) {

        Long userId = ((Number) jwt.getClaim("userId")).longValue();

        OutfitApiResponse response = outfitService.createOutfit(
                request.name(),
                request.description(),
                request.occasion(),
                request.season(),
                userId
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<OutfitApiResponse>> getUserOutfits(
            @AuthenticationPrincipal Jwt jwt) {

        Long userId = ((Number) jwt.getClaim("userId")).longValue();

        return ResponseEntity.ok(
                outfitService.getUserOutfits(userId)
        );
    }

    @DeleteMapping("/{outfitId}")
    public ResponseEntity<Void> deleteOutfit(
            @PathVariable Long outfitId,
            @AuthenticationPrincipal Jwt jwt) {

        Long userId = ((Number) jwt.getClaim("userId")).longValue();

        outfitService.deleteOutfit(outfitId, userId);

        return ResponseEntity.noContent().build();
    }

    public record OutfitRequest(
            @NotBlank(message = "Outfit name is required.")
            String name,
            String description,
            String occasion,
            String season
    ) {}
}