
package com.ayman.aifashionstylist.controller;

import com.ayman.aifashionstylist.entity.Profile;
import com.ayman.aifashionstylist.service.ProfileService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/profile")
public class ProfileController {

    private final ProfileService profileService;

    public ProfileController(ProfileService profileService) {
        this.profileService = profileService;
    }

    @PutMapping
    public ResponseEntity<ProfileResponse> saveProfile(
            @RequestBody ProfileRequest request,
            @AuthenticationPrincipal Jwt jwt) {

        Long userId = ((Number) jwt.getClaim("userId")).longValue();

        Profile profile = profileService.saveProfile(
                userId,
                request.age(),
                request.heightCm(),
                request.weightKg(),
                request.gender()
        );

        return ResponseEntity.ok(toResponse(profile));
    }

    @GetMapping
    public ResponseEntity<ProfileResponse> getProfile(
            @AuthenticationPrincipal Jwt jwt) {

        Long userId = ((Number) jwt.getClaim("userId")).longValue();

        Profile profile = profileService.getUserProfile(userId);

        return ResponseEntity.ok(toResponse(profile));
    }

    private ProfileResponse toResponse(Profile profile) {
        return new ProfileResponse(
                profile.getId(),
                profile.getAge(),
                profile.getHeightCm(),
                profile.getWeightKg(),
                profile.getGender(),
                profile.getUser().getId()
        );
    }

    public record ProfileRequest(
            Integer age,
            BigDecimal heightCm,
            BigDecimal weightKg,
            String gender
    ) {}

    public record ProfileResponse(
            Long id,
            Integer age,
            BigDecimal heightCm,
            BigDecimal weightKg,
            String gender,
            Long userId
    ) {}
}
