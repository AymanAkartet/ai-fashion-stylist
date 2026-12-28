
package com.ayman.aifashionstylist.dto;

import jakarta.validation.constraints.Size;

public class StylePreferenceRequest {

    @Size(max = 50, message = "Preferred style must not exceed 50 characters.")
    private String preferredStyle;

    @Size(max = 255, message = "Preferred colors must not exceed 255 characters.")
    private String preferredColors;

    @Size(max = 50, message = "Preferred season must not exceed 50 characters.")
    private String preferredSeason;

    public StylePreferenceRequest() {
    }

    public String getPreferredStyle() {
        return preferredStyle;
    }

    public void setPreferredStyle(String preferredStyle) {
        this.preferredStyle = preferredStyle;
    }

    public String getPreferredColors() {
        return preferredColors;
    }

    public void setPreferredColors(String preferredColors) {
        this.preferredColors = preferredColors;
    }

    public String getPreferredSeason() {
        return preferredSeason;
    }

    public void setPreferredSeason(String preferredSeason) {
        this.preferredSeason = preferredSeason;
    }
}
