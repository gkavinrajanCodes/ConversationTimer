package com.conversationalist.timer.models;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class User implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String userId;
    private String username;
    private int totalSessions;
    private int totalMinutes;
    private int level;
    private int experience;
    private List<Tree> forest;
    private List<Achievement> achievements;
    private List<TimerSession> sessionHistory;

    public User(String username) {
        this.userId = "user_" + System.currentTimeMillis();
        this.username = username;
        this.totalSessions = 0;
        this.totalMinutes = 0;
        this.level = 1;
        this.experience = 0;
        this.forest = new ArrayList<>();
        this.achievements = new ArrayList<>();
        this.sessionHistory = new ArrayList<>();
    }

    public void addSession(TimerSession session) {
        sessionHistory.add(session);
        totalSessions++;
        totalMinutes += session.getDuration();
    }

    public void addTree(Tree tree) {
        forest.add(tree);
    }

    public void addExperience(int xp) {
        experience += xp;
        updateLevel();
    }

    private void updateLevel() {
        level = (experience / 100) + 1;
    }

    public void unlockAchievement(Achievement achievement) {
        if (!hasAchievement(achievement.getAchievementId())) {
            achievements.add(achievement);
        }
    }

    public boolean hasAchievement(String achievementId) {
        return achievements.stream()
            .anyMatch(a -> a.getAchievementId().equals(achievementId));
    }

    // Getters and Setters
    public String getUserId() { return userId; }
    public String getUsername() { return username; }
    public int getTotalSessions() { return totalSessions; }
    public int getTotalMinutes() { return totalMinutes; }
    public int getLevel() { return level; }
    public int getExperience() { return experience; }
    public List<Tree> getForest() { return forest; }
    public List<Achievement> getAchievements() { return achievements; }
    public List<TimerSession> getSessionHistory() { return sessionHistory; }
    
    public void setUsername(String username) { this.username = username; }
}