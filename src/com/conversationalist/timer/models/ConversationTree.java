package com.conversationalist.timer.models;

public class ConversationTree extends Tree {
    private int conversationCount;

    public ConversationTree() {
        super(TreeType.CONVERSATION_TREE);
        this.conversationCount = 0;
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
                    "  ♣  ",
                    " /♣\\ ",
                    " /|\\ ",
                    "  |  "
                };
            case 3:
                return new String[] {
                    "  ♣♣♣  ",
                    " /♣♣♣\\ ",
                    " /♣♣♣\\ ",
                    "  |||  "
                };
            default:
                return new String[] {
                    "   ♣♣♣   ",
                    "  /♣♣♣♣♣\\  ",
                    " /♣♣♣♣♣♣♣\\ ",
                    "  /♣♣♣\\  ",
                    "   |||   "
                };
        }
    }

    @Override
    public int calculateExperience() {
        return growthLevel * 10 + conversationCount * 5;
    }

    public void incrementConversation() {
        conversationCount++;
    }

    public int getConversationCount() {
        return conversationCount;
    }
}