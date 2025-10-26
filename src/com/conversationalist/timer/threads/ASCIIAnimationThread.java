package com.conversationalist.timer.threads;

import java.util.List;

public class ASCIIAnimationThread extends Thread {
    private List<String> frames;
    private int currentFrame;
    private volatile boolean running;
    private int frameDelay;

    public ASCIIAnimationThread(List<String> frames, int frameDelay) {
        this.frames = frames;
        this.currentFrame = 0;
        this.running = true;
        this.frameDelay = frameDelay;
    }

    @Override
    public void run() {
        while (running) {
            try {
                Thread.sleep(frameDelay);
                currentFrame = (currentFrame + 1) % frames.size();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }

    public String getCurrentFrame() {
        if (frames.isEmpty()) return "";
        return frames.get(currentFrame);
    }

    public void stopAnimation() {
        running = false;
        interrupt();
    }
}
