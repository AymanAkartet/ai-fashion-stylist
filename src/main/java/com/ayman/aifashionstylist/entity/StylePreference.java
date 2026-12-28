
package com.ayman.aifashionstylist.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "style_preferences")
public class StylePreference {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "preferred_style", length = 50)
    private String preferredStyle;

    @Column(name = "preferred_colors", length = 255)
    private String preferredColors;

    @Column(name = "preferred_season", length = 50)
    private String preferredSeason;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    public StylePreference() {
    }

    public Long getId() {
        return id;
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

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
