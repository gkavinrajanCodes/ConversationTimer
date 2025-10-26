package com.conversationalist.timer.ui;

import com.conversationalist.timer.interfaces.Notifiable;
import com.conversationalist.timer.interfaces.Renderable;
import com.conversationalist.timer.models.*;
import com.conversationalist.timer.services.*;
import com.conversationalist.timer.threads.NotificationThread;
import com.conversationalist.timer.utils.TimeFormatter;
import com.conversationalist.timer.utils.ValidationUtil;
import com.conversationalist.timer.exceptions.StorageException;

import java.util.Scanner;
import java.util.List;

public class ConsoleUI implements Renderable, Notifiable {
    private Scanner scanner;
    private User currentUser;
    private UserService userService;
    private ForestManager forestManager;
    private ASCIIArtGenerator artGenerator;
    private ConversationalistTimer activeTimer;

    public ConsoleUI() {
        this.scanner = new Scanner(System.in);
        this.userService = new UserService();
        this.forestManager = new ForestManager();
        this.artGenerator = new ASCIIArtGenerator();
    }

    @Override
    public void render() {
        clear();
        System.out.println(artGenerator.generateLogo());
    }

    @Override
    public void update() {
        // Placeholder for future updates
    }

    @Override
    public void clear() {
        // Clear console (works on most terminals)
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    @Override
    public void notify(String message) {
        NotificationThread notification = new NotificationThread(message, true);
        new Thread(notification).start();
    }

    @Override
    public void playSound() {
        try {
            java.awt.Toolkit.getDefaultToolkit().beep();
        } catch (Exception e) {
            System.out.print("\007");
        }
    }

    public void start() {
        render();
        
        if (!loginOrRegister()) {
            System.out.println("Exiting application...");
            return;
        }

        displayMainMenu();
    }

    private boolean loginOrRegister() {
        System.out.println("\n1. Login");
        System.out.println("2. Register");
        System.out.println("3. Exit");
        System.out.print("\nEnter choice: ");

        String choice = scanner.nextLine().trim();

        switch (choice) {
            case "1":
                return login();
            case "2":
                return register();
            case "3":
                return false;
            default:
                System.out.println("Invalid choice!");
                return loginOrRegister();
        }
    }

    private boolean login() {
        System.out.print("\nEnter username: ");
        String username = scanner.nextLine().trim();

        try {
            currentUser = userService.loadUserByUsername(username);
            System.out.println("✓ Login successful! Welcome back, " + username);
            try { Thread.sleep(1500); } catch (InterruptedException e) {}
            return true;
        } catch (StorageException e) {
            System.out.println("✗ User not found!");
            System.out.print("Try again? (y/n): ");
            return scanner.nextLine().trim().equalsIgnoreCase("y") && login();
        }
    }

    private boolean register() {
        System.out.print("\nEnter username (min 3 characters): ");
        String username = scanner.nextLine().trim();

        if (!ValidationUtil.validateUsername(username)) {
            System.out.println("✗ Invalid username!");
            return register();
        }

        currentUser = userService.createNewUser(username);
        
        try {
            userService.saveUser(currentUser);
            System.out.println("✓ Registration successful! Welcome, " + username);
            try { Thread.sleep(1500); } catch (InterruptedException e) {}
            return true;
        } catch (StorageException e) {
            System.out.println("✗ Could not save user: " + e.getMessage());
            return false;
        }
    }

    public void displayMainMenu() {
        while (true) {
            clear();
            render();
            displayUserStats();
            
            System.out.println("\n╔════════════════ MAIN MENU ═══════════════════╗");
            System.out.println("║  1. Start Timer Session                     ║");
            System.out.println("║  2. View Forest                             ║");
            System.out.println("║  3. View Statistics                         ║");
            System.out.println("║  4. View Achievements                       ║");
            System.out.println("║  5. Save & Exit                             ║");
            System.out.println("╚═════════════════════════════════════════════╝");
            System.out.print("\nEnter choice: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    displayTimerMenu();
                    break;
                case "2":
                    displayForestView();
                    break;
                case "3":
                    displayStatistics();
                    break;
                case "4":
                    displayAchievements();
                    break;
                case "5":
                    saveAndExit();
                    return;
                default:
                    System.out.println("Invalid choice!");
                    pause();
            }
        }
    }

    private void displayUserStats() {
        System.out.println("\n┌─────────────────── USER INFO ───────────────────┐");
        System.out.printf("│ User: %-20s Level: %-6d    │\n", 
            currentUser.getUsername(), currentUser.getLevel());
        System.out.printf("│ XP: %-6d Trees: %-6d Sessions: %-6d │\n", 
            currentUser.getExperience(), 
            currentUser.getForest().size(),
            currentUser.getTotalSessions());
        
        int xpProgress = currentUser.getExperience() % 100;
        System.out.printf("│ XP Progress: %-30s │\n", 
            artGenerator.generateProgressBar(xpProgress, 100));
        System.out.println("└─────────────────────────────────────────────────┘");
    }

    private void displayTimerMenu() {
        clear();
        System.out.println(artGenerator.generateBorder("SELECT SESSION TYPE"));
        
        System.out.println("\n1. 💬 Conversation Session (25 min)");
        System.out.println("2. 🎯 Deep Focus Session (50 min)");
        System.out.println("3. ☕ Break Session (5 min)");
        System.out.println("4. ⚙️  Custom Duration");
        System.out.println("5. ← Back to Main Menu");
        System.out.print("\nEnter choice: ");

        String choice = scanner.nextLine().trim();
        SessionType type;
        int duration;

        switch (choice) {
            case "1":
                type = SessionType.CONVERSATION;
                duration = 25;
                break;
            case "2":
                type = SessionType.FOCUS;
                duration = 50;
                break;
            case "3":
                type = SessionType.BREAK;
                duration = 5;
                break;
            case "4":
                System.out.print("Enter duration in minutes (1-120): ");
                String input = scanner.nextLine().trim();

                if (ValidationUtil.validateInput(input) && ValidationUtil.validateDuration(Integer.parseInt(input))) {
                    duration = Integer.parseInt(input);
                } else {
                    System.out.println("Invalid duration! Using 25 minutes.");
                    duration = 25;
                }
                type = SessionType.CONVERSATION;
                break;
            case "5":
                return;
            default:
                System.out.println("Invalid choice!");
                pause();
                displayTimerMenu();
                return;
        }

        startTimerSession(type, duration);
    }

    private void startTimerSession(SessionType type, int duration) {
        clear();
        System.out.println(artGenerator.generateBorder("TIMER SESSION"));
        System.out.println("\nSession Type: " + type.getDisplayName());
        System.out.println("Duration: " + duration + " minutes");
        System.out.println("\nStarting session...\n");

        activeTimer = new ConversationalistTimer(currentUser, userService);
        activeTimer.startSession(type, duration);

        // Monitor timer in main thread
        while (activeTimer.getStatus() == TimerStatus.RUNNING || 
               activeTimer.getStatus() == TimerStatus.PAUSED) {
            displayTimerScreen();
            
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }

        if (activeTimer.getStatus() == TimerStatus.COMPLETED) {
            notify("🎉 Session Complete! Tree planted! +" + (duration * 2) + " XP");
            artGenerator.animateGrowth(null);
            try {
                userService.saveUser(currentUser);
            } catch (StorageException e) {
                System.out.println("Warning: Could not save progress: " + e.getMessage());
            }
        }

        pause();
    }

    private void displayTimerScreen() {
        clear();
        System.out.println(artGenerator.generateBorder("SESSION IN PROGRESS"));
        
        long remaining = activeTimer.getRemainingTime();
        long total = activeTimer.getDuration();
        
        System.out.println("\n" + " ".repeat(20) + TimeFormatter.formatDuration(remaining));
        System.out.println("\n" + artGenerator.generateProgressBar(
            (int)(total - remaining), (int)total));
        
        System.out.println("\n" + " ".repeat(25) + getAnimationFrame());
        
        System.out.println("\n\nStatus: " + 
            (activeTimer.getStatus() == TimerStatus.RUNNING ? "⏱️  Running" : "⏸️  Paused"));
        
        System.out.println("\n[P] Pause/Resume  [S] Stop  [Enter] Refresh");
        
        // Check for input (non-blocking simulation)
        // haven't added this code yet, will do it later in the upcoming release
        // Note: Pause/Stop functionality can be added in future version
        // For now, timer runs to completion
    }

    private String getAnimationFrame() {
        String[] frames = {"🌱", "🌿", "🌳", "🌲"};
        try {
            long time = System.currentTimeMillis();
            int index = (int)((time / 500) % frames.length);
            // Ensure index is within bounds
            if (index < 0) index = 0;
            if (index >= frames.length) index = frames.length - 1;
            return frames[index];
        } catch (Exception e) {
            return "🌱"; // Default fallback
        }
    }

    private void handleTimerInput() {
        try {
            String input = scanner.nextLine().toLowerCase().trim();
            switch (input) {
                case "p":
                    if (activeTimer.getStatus() == TimerStatus.RUNNING) {
                        activeTimer.pause();
                    } else {
                        activeTimer.resume();
                    }
                    break;
                case "s":
                    activeTimer.stop();
                    break;
            }
        } catch (Exception e) {
            // Ignore input errors
        }
    }

    private void displayForestView() {
        clear();
        System.out.println(forestManager.getForestASCII(currentUser.getForest()));
        pause();
    }

    private void displayStatistics() {
        clear();
        System.out.println(artGenerator.generateBorder("STATISTICS"));
        
        System.out.println("\n╔══════════════════ OVERVIEW ═════════════════════╗");
        System.out.printf("║ Total Sessions:     %-27d ║\n", currentUser.getTotalSessions());
        System.out.printf("║ Total Minutes:      %-27d ║\n", currentUser.getTotalMinutes());
        System.out.printf("║ Current Level:      %-27d ║\n", currentUser.getLevel());
        System.out.printf("║ Forest Size:        %-27d ║\n", currentUser.getForest().size());
        System.out.printf("║ Achievements:       %-27d ║\n", currentUser.getAchievements().size());
        System.out.println("╚═════════════════════════════════════════════════╝");
        
        System.out.println("\n╔════════════ RECENT SESSIONS ═══════════════╗");
        List<TimerSession> history = currentUser.getSessionHistory();
        int count = Math.min(5, history.size());
        
        if (count == 0) {
            System.out.println("║ No sessions yet. Start your first session! ║");
        } else {
            for (int i = history.size() - 1; i >= history.size() - count; i--) {
                TimerSession session = history.get(i);
                System.out.printf("║ %s - %d min %-20s║\n", 
                    session.getSessionType(), 
                    session.getDuration(),
                    "");
            }
        }
        System.out.println("╚════════════════════════════════════════════╝");
        
        pause();
    }

    private void displayAchievements() {
        clear();
        System.out.println(artGenerator.generateBorder("ACHIEVEMENTS"));
        
        System.out.println("\n╔════════════ UNLOCKED ═══════════════╗");
        List<Achievement> unlocked = currentUser.getAchievements();
        
        if (unlocked.isEmpty()) {
            System.out.println("║ No achievements yet!               ║");
            System.out.println("║ Complete sessions to unlock them!  ║");
        } else {
            for (Achievement achievement : unlocked) {
                System.out.printf("║ %s %-30s ║\n", 
                    achievement.getIconASCII(), 
                    achievement.getName());
                System.out.printf("║    %-33s ║\n", achievement.getDescription());
            }
        }
        System.out.println("╚════════════════════════════════════╝");
        
        System.out.println("\n╔════════════ AVAILABLE ══════════════╗");
        System.out.println("║ 🌱 First Steps - Complete 1 session ║");
        System.out.println("║ 🏆 Dedicated - Complete 10 sessions ║");
        System.out.println("║ 🌲 Forest Starter - Grow 5 trees    ║");
        System.out.println("║ ⚡ Speed Runner - Complete 20 sessions║");
        System.out.println("║ 🌟 Master - Reach level 10          ║");
        System.out.println("║ 💯 Century - Complete 100 minutes   ║");
        System.out.println("╚════════════════════════════════════╝");
        
        pause();
    }

    private void saveAndExit() {
        System.out.println("\nSaving your progress...");
        try {
            userService.saveUser(currentUser);
            System.out.println("✓ Progress saved successfully!");
        } catch (StorageException e) {
            System.out.println("✗ Warning: Could not save progress: " + e.getMessage());
        }
        
        System.out.println("\nThank you for using Conversationalist Timer!");
        System.out.println("Keep growing your forest! 🌲");
        scanner.close();
    }

    private void pause() {
        System.out.print("\nPress Enter to continue...");
        scanner.nextLine();
    }
}