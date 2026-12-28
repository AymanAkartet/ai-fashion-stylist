
package com.ayman.aifashionstylist.controller;

import com.ayman.aifashionstylist.entity.StylePreference;
import com.ayman.aifashionstylist.service.StylePreferenceService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/style-preferences")
public class StylePreferenceController {

    private final StylePreferenceService stylePreferenceService;

    public StylePreferenceController(
            StylePreferenceService stylePreferenceService) {
        this.stylePreferenceService = stylePreferenceService;
    }

    @PutMapping
    public ResponseEntity<StylePreferenceResponse> savePreferences(
            @RequestBody StylePreferenceRequest request,
            @AuthenticationPrincipal Jwt jwt) {

        Long userId = ((Number) jwt.getClaim("userId")).longValue();

        StylePreference preference =
                stylePreferenceService.savePreferences(
                        userId,
                        request.preferredStyle(),
                        request.preferredColors(),
                        request.preferredSeason()
                );

        return ResponseEntity.ok(toResponse(preference));
    }

    @GetMapping
    public ResponseEntity<StylePreferenceResponse> getPreferences(
            @AuthenticationPrincipal Jwt jwt) {

        Long userId = ((Number) jwt.getClaim("userId")).longValue();

        StylePreference preference =
                stylePreferenceService.getUserPreferences(userId);

        return ResponseEntity.ok(toResponse(preference));
    }

    private StylePreferenceResponse toResponse(
            StylePreference preference) {

        return new StylePreferenceResponse(
                preference.getId(),
                preference.getPreferredStyle(),
                preference.getPreferredColors(),
                preference.getPreferredSeason(),
                preference.getUser().getId()
        );
    }

    public record StylePreferenceRequest(
            String preferredStyle,
            String preferredColors,
            String preferredSeason
    ) {}

    public record StylePreferenceResponse(
            Long id,
            String preferredStyle,
            String preferredColors,
            String preferredSeason,
            Long userId
    ) {}
}
