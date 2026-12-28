
package com.ayman.aifashionstylist.mapper;

import com.ayman.aifashionstylist.dto.ProfileResponse;
import com.ayman.aifashionstylist.entity.Profile;

public class ProfileMapper {

    private ProfileMapper() {
    }

    public static ProfileResponse toResponse(Profile profile) {

        if (profile == null) {
            return null;
        }

        return new ProfileResponse(
                profile.getId(),
                profile.getAge(),
                profile.getHeightCm(),
                profile.getWeightKg(),
                profile.getGender(),
                profile.getUser().getId()
        );
    }
}
