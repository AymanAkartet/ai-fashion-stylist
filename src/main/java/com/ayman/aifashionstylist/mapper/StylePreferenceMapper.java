package com.ayman.aifashionstylist.mapper;

import com.ayman.aifashionstylist.dto.StylePreferenceResponse;
import com.ayman.aifashionstylist.entity.StylePreference;

public class StylePreferenceMapper {

    private StylePreferenceMapper() {
    }

    public static StylePreferenceResponse toResponse(StylePreference preference) {

        if (preference == null) {
            return null;
        }

        return new StylePreferenceResponse(
                preference.getId(),
                preference.getPreferredStyle(),
                preference.getPreferredColors(),
                preference.getPreferredSeason(),
                preference.getUser().getId()
        );
    }
}