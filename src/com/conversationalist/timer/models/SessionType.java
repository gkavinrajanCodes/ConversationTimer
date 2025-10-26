package com.conversationalist.timer.models;

public enum SessionType {
    CONVERSATION(25, "Conversation Session"),
    FOCUS(50, "Deep Focus Session"),
    BREAK(5, "Break Time");

    private final int defaultDuration;
    private final String displayName;

    SessionType(int defaultDuration, String displayName) {
        this.defaultDuration = defaultDuration;
        this.displayName = displayName;
    }

    public int getDefaultDuration() {
        return defaultDuration;
    }

    public String getDisplayName() {
        return displayName;
    }
}