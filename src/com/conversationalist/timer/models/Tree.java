package com.conversationalist.timer.models;

import java.io.Serializable;

public abstract class Tree implements Serializable {
    private static final long serialVersionUID = 1L;
    
    protected String treeId;
    protected TreeType type;
    protected int age;
    protected int health;
    protected int growthLevel;

    public Tree(TreeType type) {
        this.treeId = "tree_" + System.currentTimeMillis() + "_" + (int)(Math.random() * 1000);
        this.type = type;
        this.age = 0;
        this.health = 100;
        this.growthLevel = 0;
    }

    // Abstract methods
    public abstract String[] getASCIIRepresentation();
    public abstract int calculateExperience();

    // Concrete methods
    public void grow(int amount) {
        this.growthLevel = Math.min(100, this.growthLevel + amount);
        this.age++;
    }

    public int getGrowthStage() {
        return Math.min(growthLevel / 25, 4);
    }

    // Getters and Setters
    public String getTreeId() { return treeId; }
    public TreeType getType() { return type; }
    public int getAge() { return age; }
    public int getHealth() { return health; }
    public int getGrowthLevel() { return growthLevel; }
    
    public void setHealth(int health) { this.health = health; }
    public void setGrowthLevel(int growthLevel) { this.growthLevel = growthLevel; }
}