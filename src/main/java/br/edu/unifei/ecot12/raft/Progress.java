package br.edu.unifei.ecot12.raft;

import java.util.ArrayList;
import java.util.List;

public class Progress {
    private static Progress instance = new Progress();
    private int dayCounter;
    private List<String> achievements = new ArrayList<>();

    // Constructor
    private Progress() {
        this.dayCounter = 0;
    }

    // Singleton Pattern
    public static Progress getProgress() {
        if (instance == null) {
            instance = new Progress();
        }
        System.out.println("=== Progress ===");
        System.out.println("Day: " + instance.getDayCounter());
        System.out.println("Achievements: " + instance.getAchievements());
        System.out.println("================");
        return instance;
    }

    // Methods
    public void newDay() {
        System.out.println("+ System: A new day has begun!");
        this.dayCounter++;
    }
    public void newAchievement(String achievement) {
        System.out.println("+++ New Achievement Unlocked: " + achievement);
        this.achievements.add(achievement);
    }


    // Getters and Setters
    public int getDayCounter() {
        return dayCounter;
    }
    public void setDayCounter(int dayCounter) {
        this.dayCounter = dayCounter;
    }
    public List<String> getAchievements() {
        return achievements;
    }
    public void setAchievements(List<String> achievements) {
        this.achievements = achievements;
    }
}
