package com.conversationalist.timer.ui;

import com.conversationalist.timer.models.Tree;

public class ASCIIArtGenerator {
    public String generateTree(Tree tree) {
        String[] lines = tree.getASCIIRepresentation();
        StringBuilder result = new StringBuilder();
        for (String line : lines) {
            result.append(line).append("\n");
        }
        return result.toString();
    }

    public String generateProgressBar(int progress, int total) {
        int barWidth = 30;
        int filled = (int) ((progress / (double) total) * barWidth);
        
        StringBuilder bar = new StringBuilder("[");
        for (int i = 0; i < barWidth; i++) {
            if (i < filled) {
                bar.append("█");
            } else {
                bar.append("░");
            }
        }
        bar.append("]");
        
        int percentage = (int) ((progress / (double) total) * 100);
        bar.append(String.format(" %d%%", percentage));
        
        return bar.toString();
    }

    public String generateBorder(String title) {
        int width = 60;
        int titleLen = title.length();
        int padding = (width - titleLen - 2) / 2;
        
        StringBuilder border = new StringBuilder();
        border.append("╔").append("═".repeat(width)).append("╗\n");
        border.append("║").append(" ".repeat(padding));
        border.append(title);
        border.append(" ".repeat(width - padding - titleLen)).append("║\n");
        border.append("╚").append("═".repeat(width)).append("╝\n");
        
        return border.toString();
    }

    public void animateGrowth(Tree tree) {
        String[] frames = {
            "🌱 Seed planted...",
            "🌿 Sprouting...",
            "🌳 Growing...",
            "🌲 Tree matured!"
        };

        for (String frame : frames) {
            System.out.print("\r" + frame);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        System.out.println();
    }

    public String generateLogo() {
        return """
            ╔═══════════════════════════════════════════════════════════╗
            ║                                                           ║
            ║     ░█▀▀ █▀█ █▄░█ █░█ █▀▀ █▀█ █▀ ▄▀█ ▀█▀ █ █▀█ █▄░█       ║
            ║     ░█▄▄ █▄█ █░▀█ ▀▄▀ ██▄ █▀▄ ▄█ █▀█ ░█░ █ █▄█ █░▀█       ║
            ║                                                           ║
            ║                  ▀█▀ █ █▀▄▀█ █▀▀ █▀█                      ║
            ║                  ░█░ █ █░▀░█ ██▄ █▀▄                      ║
            ║                                                           ║
            ╚═══════════════════════════════════════════════════════════╝
            """;
    }
}