package com.conversationalist.timer.services;

import com.conversationalist.timer.abstracts.BaseTimer;
import com.conversationalist.timer.models.*;
import com.conversationalist.timer.threads.TimerThread;

public class ConversationalistTimer extends BaseTimer {
    private TimerThread timerThread;
    private TimerSession currentSession;
    private User user;
    private UserService userService;

    public ConversationalistTimer(User user, UserService userService) {
        super();
        this.user = user;
        this.userService = userService;
    }

    public void startSession(SessionType type, int durationMinutes) {
        currentSession = new TimerSession(user.getUserId(), type, durationMinutes);
        this.duration = durationMinutes * 60L;
        this.remainingTime = duration;
        this.status = TimerStatus.RUNNING;

        timerThread = new TimerThread(this);
        timerThread.start();
    }

    @Override
    public void pause() {
        super.pause();
        if (timerThread != null) {
            timerThread.pauseTimer();
        }
    }

    @Override
    public void resume() {
        super.resume();
        if (timerThread != null) {
            timerThread.resumeTimer();
        }
    }

    @Override
    public void stop() {
        super.stop();
        if (timerThread != null) {
            timerThread.stopTimer();
        }
    }

    public void tick() {
        remainingTime--;
        onTimerTick();
    }

    public void complete() {
        onTimerComplete();
    }

    @Override
    protected void onTimerComplete() {
        status = TimerStatus.COMPLETED;
        currentSession.complete();
        
        // Award experience
        int xpGained = currentSession.getDuration() * 2;
        userService.awardExperience(user, xpGained);
        
        // Plant tree
        Tree newTree = currentSession.getSessionType() == SessionType.CONVERSATION 
            ? new ConversationTree() 
            : new FocusTree();
        newTree.grow(25);
        user.addTree(newTree);
        
        // Add session to history
        user.addSession(currentSession);
        
        // Check achievements
        AchievementEngine engine = new AchievementEngine();
        engine.checkAchievements(user);
    }

    @Override
    protected void onTimerTick() {
        // Can be used for UI updates
    }

    public TimerSession getCurrentSession() {
        return currentSession;
    }
}
