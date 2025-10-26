package com.conversationalist.timer.threads;

public class NotificationThread implements Runnable {
    private String message;
    private boolean soundEnabled;

    public NotificationThread(String message, boolean soundEnabled) {
        this.message = message;
        this.soundEnabled = soundEnabled;
    }

    @Override
    public void run() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("🔔 NOTIFICATION: " + message);
        System.out.println("=".repeat(50) + "\n");
        
        if (soundEnabled) {
            playBeep();
        }
    }

    private void playBeep() {
        try {
            java.awt.Toolkit.getDefaultToolkit().beep();
        } catch (Exception e) {
            System.out.print("\007"); // Bell character
        }
    }
}
