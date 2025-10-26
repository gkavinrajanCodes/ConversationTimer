package com.conversationalist.timer.threads;

import com.conversationalist.timer.services.ConversationalistTimer;

public class TimerThread extends Thread {
    private ConversationalistTimer timer;
    private volatile boolean running;
    private volatile boolean paused;

    public TimerThread(ConversationalistTimer timer) {
        this.timer = timer;
        this.running = true;
        this.paused = false;
    }

    @Override
    public void run() {
        while (running && timer.getRemainingTime() > 0) {
            synchronized (this) {
                while (paused) {
                    try {
                        wait();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                }
            }

            try {
                Thread.sleep(1000);
                timer.tick();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
        
        if (timer.getRemainingTime() <= 0) {
            timer.complete();
        }
    }

    public synchronized void pauseTimer() {
        paused = true;
    }

    public synchronized void resumeTimer() {
        paused = false;
        notify();
    }

    public void stopTimer() {
        running = false;
        resumeTimer(); // Wake up if paused
        interrupt();
    }
}