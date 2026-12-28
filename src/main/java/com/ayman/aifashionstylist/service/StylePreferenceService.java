
package com.ayman.aifashionstylist.service;

import com.ayman.aifashionstylist.entity.StylePreference;
import com.ayman.aifashionstylist.entity.User;
import com.ayman.aifashionstylist.repository.StylePreferenceRepository;
import com.ayman.aifashionstylist.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class StylePreferenceService {

    private final StylePreferenceRepository stylePreferenceRepository;
    private final UserRepository userRepository;

    public StylePreferenceService(
            StylePreferenceRepository stylePreferenceRepository,
            UserRepository userRepository) {
        this.stylePreferenceRepository = stylePreferenceRepository;
        this.userRepository = userRepository;
    }

    public StylePreference savePreferences(
            Long userId,
            String preferredStyle,
            String preferredColors,
            String preferredSeason) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new IllegalArgumentException("User not found."));

        StylePreference preferences = stylePreferenceRepository
                .findByUserId(userId)
                .orElseGet(StylePreference::new);

        preferences.setUser(user);
        preferences.setPreferredStyle(preferredStyle);
        preferences.setPreferredColors(preferredColors);
        preferences.setPreferredSeason(preferredSeason);

        return stylePreferenceRepository.save(preferences);
    }

    @Transactional(readOnly = true)
    public StylePreference getUserPreferences(Long userId) {

        return stylePreferenceRepository.findByUserId(userId)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Style preferences not found."));
    }
}
