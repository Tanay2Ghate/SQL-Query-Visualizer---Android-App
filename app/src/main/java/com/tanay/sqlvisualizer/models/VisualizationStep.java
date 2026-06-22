package com.tanay.sqlvisualizer.models;

public class VisualizationStep {
    private int stepNumber;
    private String iconEmoji;
    private String title;
    private String description;

    public VisualizationStep(int stepNumber, String iconEmoji, String title, String description) {
        this.stepNumber = stepNumber;
        this.iconEmoji = iconEmoji;
        this.title = title;
        this.description = description;
    }

    public int getStepNumber() { return stepNumber; }
    public String getIconEmoji() { return iconEmoji; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
}
