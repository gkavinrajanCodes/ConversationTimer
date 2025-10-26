package com.conversationalist.timer;

import com.conversationalist.timer.ui.ConsoleUI;
import com.conversationalist.timer.utils.Logger;

public class Main {
    public static void main(String[] args) {
        Logger logger = Logger.getInstance();
        logger.log("Conversationalist Timer Application Started");

        try {
            ConsoleUI ui = new ConsoleUI();
            ui.start();
        } catch (Exception e) {
            logger.logError(e);
            System.err.println("An error occurred: " + e.getMessage());
            e.printStackTrace();
        }

        logger.log("Application Terminated");
    }
}