package com.conversationalist.timer.models;

public class FocusTree extends Tree {
    private int focusDuration;

    public FocusTree() {
        super(TreeType.FOCUS_TREE);
        this.focusDuration = 0;
    }

    @Override
    public String[] getASCIIRepresentation() {
        int stage = getGrowthStage();
        switch(stage) {
            case 0:
                return new String[] {
                    "     ",
                    "  .  ",
                    "  |  "
                };
            case 1:
                return new String[] {
                    "  ^  ",
                    " /|\\ ",
                    "  |  "
                };
            case 2:
                return new String[] {
                    "  ♠  ",
                    " /♠\\ ",
                    " /|\\ ",
                    "  |  "
                };
            case 3:
                return new String[] {
                    "  ♠♠♠  ",
                    " /♠♠♠\\ ",
                    " /♠♠♠\\ ",
                    "  |||  "
                };
            default:
                return new String[] {
                    "   ♠♠♠   ",
                    "  /♠♠♠♠♠\\  ",
                    " /♠♠♠♠♠♠♠\\ ",
                    "  /♠♠♠\\  ",
                    "   |||   "
                };
        }
    }

    @Override
    public int calculateExperience() {
        return growthLevel * 10 + focusDuration * 2;
    }

    public void addFocusDuration(int minutes) {
        focusDuration += minutes;
    }

    public int getFocusDuration() {
        return focusDuration;
    }
}
