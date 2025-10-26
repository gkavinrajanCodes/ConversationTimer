package com.conversationalist.timer.abstracts;

import com.conversationalist.timer.interfaces.Timeable;
import com.conversationalist.timer.models.TimerStatus;

public abstract class BaseTimer implements Timeable {
    protected long duration;
    protected long remainingTime;
    protected TimerStatus status;

    public BaseTimer() {
        this.status = TimerStatus.IDLE;
    }

    @Override
    public void start() {
        if (status == TimerStatus.IDLE) {
            remainingTime = duration;
            status = TimerStatus.RUNNING;
        }
    }

    @Override
    public void pause() {
        if (status == TimerStatus.RUNNING) {
            status = TimerStatus.PAUSED;
        }
    }

    @Override
    public void resume() {
        if (status == TimerStatus.PAUSED) {
            status = TimerStatus.RUNNING;
        }
    }

    @Override
    public void stop() {
        status = TimerStatus.IDLE;
        remainingTime = 0;
    }

    @Override
    public long getRemainingTime() {
        return remainingTime;
    }

    // Abstract methods
    protected abstract void onTimerComplete();
    protected abstract void onTimerTick();

    // Getters
    public TimerStatus getStatus() { return status; }
    public long getDuration() { return duration; }
}