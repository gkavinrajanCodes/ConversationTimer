package com.conversationalist.timer.services;

import com.conversationalist.timer.models.Achievement;
import com.conversationalist.timer.models.User;
import java.util.ArrayList;
import java.util.List;

public class AchievementEngine {
    private List<Achievement> predefinedAchievements;

    public AchievementEngine() {
        initializeAchievements();
    }

    private void initializeAchievements() {
        predefinedAchievements = new ArrayList<>();
        predefinedAchievements.add(new Achievement(
            "first_session", "First Steps", 
            "Complete your first session", "🌱"));
        predefinedAchievements.add(new Achievement(
            "dedicated", "Dedicated", 
            "Complete 10 sessions", "🏆"));
        predefinedAchievements.add(new Achievement(
            "forest_starter", "Forest Starter", 
            "Grow 5 trees", "🌲"));
        predefinedAchievements.add(new Achievement(
            "speed_runner", "Speed Runner", 
            "Complete 20 sessions", "⚡"));
        predefinedAchievements.add(new Achievement(
            "master", "Master", 
            "Reach level 10", "🌟"));
        predefinedAchievements.add(new Achievement(
            "century", "Century", 
            "Complete 100 minutes of focus", "💯"));
    }

    public List<Achievement> checkAchievements(User user) {
        List<Achievement> newAchievements = new ArrayList<>();

        if (user.getTotalSessions() == 1 && !user.hasAchievement("first_session")) {
            Achievement achievement = findAchievement("first_session");
            user.unlockAchievement(achievement);
            newAchievements.add(achievement);
        }

        if (user.getTotalSessions() >= 10 && !user.hasAchievement("dedicated")) {
            Achievement achievement = findAchievement("dedicated");
            user.unlockAchievement(achievement);
            newAchievements.add(achievement);
        }

        if (user.getForest().size() >= 5 && !user.hasAchievement("forest_starter")) {
            Achievement achievement = findAchievement("forest_starter");
            user.unlockAchievement(achievement);
            newAchievements.add(achievement);
        }

        if (user.getTotalSessions() >= 20 && !user.hasAchievement("speed_runner")) {
            Achievement achievement = findAchievement("speed_runner");
            user.unlockAchievement(achievement);
            newAchievements.add(achievement);
        }

        if (user.getLevel() >= 10 && !user.hasAchievement("master")) {
            Achievement achievement = findAchievement("master");
            user.unlockAchievement(achievement);
            newAchievements.add(achievement);
        }

        if (user.getTotalMinutes() >= 100 && !user.hasAchievement("century")) {
            Achievement achievement = findAchievement("century");
            user.unlockAchievement(achievement);
            newAchievements.add(achievement);
        }

        return newAchievements;
    }

    private Achievement findAchievement(String id) {
        return predefinedAchievements.stream()
            .filter(a -> a.getAchievementId().equals(id))
            .findFirst()
            .orElse(null);
    }

    public List<Achievement> getAllAchievements() {
        return new ArrayList<>(predefinedAchievements);
    }
}
