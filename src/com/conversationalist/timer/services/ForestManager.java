package com.conversationalist.timer.services;

import com.conversationalist.timer.models.Tree;
import com.conversationalist.timer.models.User;
import java.util.List;

public class ForestManager {
    public void plantTree(User user, Tree tree) {
        user.addTree(tree);
    }

    public void removeTree(User user, String treeId) {
        user.getForest().removeIf(tree -> tree.getTreeId().equals(treeId));
    }

    public String getForestASCII(List<Tree> trees) {
        if (trees.isEmpty()) {
            return "Your forest is empty. Complete sessions to grow trees!";
        }

        StringBuilder forest = new StringBuilder();
        forest.append("\n");
        forest.append("═".repeat(60)).append("\n");
        forest.append("                    YOUR FOREST\n");
        forest.append("═".repeat(60)).append("\n\n");

        int treesPerRow = 5;
        for (int i = 0; i < trees.size(); i += treesPerRow) {
            int endIndex = Math.min(i + treesPerRow, trees.size());
            List<Tree> rowTrees = trees.subList(i, endIndex);
            
            // Find max height
            int maxHeight = 0;
            for (Tree tree : rowTrees) {
                maxHeight = Math.max(maxHeight, tree.getASCIIRepresentation().length);
            }

            // Print each line
            for (int line = 0; line < maxHeight; line++) {
                for (Tree tree : rowTrees) {
                    String[] ascii = tree.getASCIIRepresentation();
                    if (line < ascii.length) {
                        forest.append(String.format("%-12s", ascii[line]));
                    } else {
                        forest.append("            ");
                    }
                }
                forest.append("\n");
            }

            // Print tree info
            for (Tree tree : rowTrees) {
                forest.append(String.format("  Lv.%-7d", tree.getGrowthStage()));
            }
            forest.append("\n\n");
        }

        forest.append("═".repeat(60)).append("\n");
        forest.append(String.format("Total Trees: %d\n", trees.size()));
        
        return forest.toString();
    }
}