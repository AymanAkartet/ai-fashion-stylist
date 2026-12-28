
package com.ayman.aifashionstylist.service;

import com.ayman.aifashionstylist.entity.Profile;
import com.ayman.aifashionstylist.entity.User;
import com.ayman.aifashionstylist.repository.ProfileRepository;
import com.ayman.aifashionstylist.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@Transactional
public class ProfileService {

    private final ProfileRepository profileRepository;
    private final UserRepository userRepository;

    public ProfileService(
            ProfileRepository profileRepository,
            UserRepository userRepository) {
        this.profileRepository = profileRepository;
        this.userRepository = userRepository;
    }

    public Profile saveProfile(
            Long userId,
            Integer age,
            BigDecimal heightCm,
            BigDecimal weightKg,
            String gender) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new IllegalArgumentException("User not found."));

        if (age != null && (age < 13 || age > 120)) {
            throw new IllegalArgumentException(
                    "Age must be between 13 and 120.");
        }

        if (heightCm != null &&
                (heightCm.compareTo(BigDecimal.ZERO) <= 0 ||
                        heightCm.compareTo(new BigDecimal("300")) > 0)) {
            throw new IllegalArgumentException("Invalid height.");
        }

        if (weightKg != null &&
                (weightKg.compareTo(BigDecimal.ZERO) <= 0 ||
                        weightKg.compareTo(new BigDecimal("500")) > 0)) {
            throw new IllegalArgumentException("Invalid weight.");
        }

        Profile profile = profileRepository.findByUserId(userId)
                .orElseGet(Profile::new);

        profile.setUser(user);
        profile.setAge(age);
        profile.setHeightCm(heightCm);
        profile.setWeightKg(weightKg);
        profile.setGender(gender);

        return profileRepository.save(profile);
    }

    @Transactional(readOnly = true)
    public Profile getUserProfile(Long userId) {

        return profileRepository.findByUserId(userId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Profile not found."));
    }
}
