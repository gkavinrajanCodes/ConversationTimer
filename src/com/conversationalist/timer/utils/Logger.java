package com.conversationalist.timer.utils;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Logger {
    private static Logger instance;
    private String logFile;
    private DateTimeFormatter formatter;

    private Logger() {
        this.logFile = "data/app.log";
        this.formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        ensureLogFile();
    }

    public static Logger getInstance() {
        if (instance == null) {
            synchronized (Logger.class) {
                if (instance == null) {
                    instance = new Logger();
                }
            }
        }
        return instance;
    }

    private void ensureLogFile() {
        try {
            new java.io.File("data").mkdirs();
            new java.io.File(logFile).createNewFile();
        } catch (IOException e) {
            System.err.println("Could not create log file: " + e.getMessage());
        }
    }

    public void log(String message) {
        String timestamp = LocalDateTime.now().format(formatter);
        String logMessage = String.format("[%s] %s", timestamp, message);
        
        System.out.println(logMessage);
        
        try (PrintWriter writer = new PrintWriter(new FileWriter(logFile, true))) {
            writer.println(logMessage);
        } catch (IOException e) {
            System.err.println("Could not write to log: " + e.getMessage());
        }
    }

    public void logError(Exception e) {
        log("ERROR: " + e.getMessage());
        e.printStackTrace();
    }
}