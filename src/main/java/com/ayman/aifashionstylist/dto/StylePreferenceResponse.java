
package com.ayman.aifashionstylist.dto;

public class StylePreferenceResponse {

    private Long id;
    private String preferredStyle;
    private String preferredColors;
    private String preferredSeason;
    private Long userId;

    public StylePreferenceResponse() {
    }

    public StylePreferenceResponse(
            Long id,
            String preferredStyle,
            String preferredColors,
            String preferredSeason,
            Long userId) {

        this.id = id;
        this.preferredStyle = preferredStyle;
        this.preferredColors = preferredColors;
        this.preferredSeason = preferredSeason;
        this.userId = userId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }
}
