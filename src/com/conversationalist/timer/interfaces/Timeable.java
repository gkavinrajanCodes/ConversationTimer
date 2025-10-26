package com.conversationalist.timer.interfaces;

public interface Timeable {
    void start();
    void pause();
    void resume();
    void stop();
    long getRemainingTime();
}