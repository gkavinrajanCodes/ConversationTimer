package com.conversationalist.timer.models;

import java.io.Serializable;
import java.time.LocalDateTime;

public class Achievement implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String achievementId;
    private String name;
    private String description;
    private LocalDateTime unlockedAt;
    private String iconASCII;

    public Achievement(String id, String name, String description, String icon) {
        this.achievementId = id;
        this.name = name;
        this.description = description;
        this.iconASCII = icon;
        this.unlockedAt = LocalDateTime.now();
    }

    // Getters
    public String getAchievementId() { return achievementId; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public LocalDateTime getUnlockedAt() { return unlockedAt; }
    public String getIconASCII() { return iconASCII; }
}
