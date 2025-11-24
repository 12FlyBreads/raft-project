package br.edu.unifei.ecot12.raft;

import java.util.List;

public class Seagull extends Animal {
    private double health;

    // Constructor
    protected Seagull() { 
        this.health = 10.0;
        this.setBiome("Island");
        this.setDrops(List.of(new Drops(new Sustenance("Raw Drumstick", 20, 20.0, -0.0, true), 2), 
                              new Drops(new Material("Seagull Feather", 20, false), 6)));
        System.out.println("+ System: A seagull has been created.");
    }

    // Getters and Setters
    public double getHealth() {
        return health;
    }
    public void setHealth(double health) {
        this.health = health;
    }
}