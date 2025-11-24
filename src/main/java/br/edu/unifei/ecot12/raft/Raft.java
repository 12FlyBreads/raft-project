package br.edu.unifei.ecot12.raft;

import java.util.ArrayList;
import java.util.List;

public class Raft extends Environment {
    private List<Foundation> foundations = new ArrayList<>();
    private boolean anchorDown;
    private DirectionEnum direction;
    private float speed;
    private List<Survivor> survivors = new ArrayList<>();
    
    // Implemented Abstract Method
    @Override
    public void currentWeather(WeatherEnum weather) {
        this.weather = weather;
        System.out.println("+ System: Raft weather changed to " + weather + ".");
    }

    // Constructor
    public Raft(String name) {
        this.setName(name);
        this.anchorDown = false;
        this.direction = DirectionEnum.NORTH;
        this.speed = 1.0f;
        this.foundations = new ArrayList<>();
        this.foundations.add(new Foundation("Square", "Wood", 100));
        System.out.println("+ System: Raft created with initial foundation.");
    }

    // Methods
    public void listFoundations() {
        System.out.println("=== Foundations on Raft ===");
        for (Foundation foundation : foundations) {
            System.out.println("- Format: " + foundation.getFormat() + ", Material: " + foundation.getMaterial() + ", Resistance: " + foundation.getResistance());
        }
        System.out.println("===========================");
    }

    // Getters and Setters
    public boolean isAnchorDown() {
        return anchorDown;
    }
    public void setAnchorDown(boolean anchorDown) {
        this.anchorDown = anchorDown;
    }
    public DirectionEnum getDirection() {
        return direction;
    }
    public void setDirection(DirectionEnum direction) {
        this.direction = direction;
    }
    public float getSpeed() {
        return speed;
    }
    public void setSpeed(float speed) {
        this.speed = speed;
    }
    public List<Survivor> getSurvivors() {
        return survivors;
    }
    public void setSurvivors(List<Survivor> survivors) {
        this.survivors = survivors;
    }
    public List<Foundation> getFoundations() {
        return foundations;
    }
    public void setFoundations(List<Foundation> foundations) {
        this.foundations = foundations;
    }
}