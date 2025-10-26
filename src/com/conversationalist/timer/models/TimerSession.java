package com.conversationalist.timer.models;

import java.io.Serializable;
import java.time.LocalDateTime;

public class TimerSession implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String sessionId;
    private String userId;
    private int duration;
    private SessionType sessionType;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private boolean completed;
    private int treesGrown;

    public TimerSession(String userId, SessionType type, int duration) {
        this.sessionId = "session_" + System.currentTimeMillis();
        this.userId = userId;
        this.sessionType = type;
        this.duration = duration;
        this.startTime = LocalDateTime.now();
        this.completed = false;
        this.treesGrown = 0;
    }

    public void complete() {
        this.completed = true;
        this.endTime = LocalDateTime.now();
        this.treesGrown = 1;
    }

    // Getters and Setters
    public String getSessionId() { return sessionId; }
    public String getUserId() { return userId; }
    public int getDuration() { return duration; }
    public SessionType getSessionType() { return sessionType; }
    public LocalDateTime getStartTime() { return startTime; }
    public LocalDateTime getEndTime() { return endTime; }
    public boolean isCompleted() { return completed; }
    public int getTreesGrown() { return treesGrown; }
}
