package br.edu.unifei.ecot12.raft;

import java.util.List;

public class Shark extends Animal {
    private double health;
    private double damage;

    // Constructor
    protected Shark() { 
        this.health = 150.0;
        this.damage = 30.0;
        this.setBiome("Ocean");;
        this.setDrops(List.of(new Drops(new Sustenance("Shark Meat", 4, 20.0, -10.0, true), 4), 
                              new Drops(new Tool("Shark Head", 20, 100), 1)));
        System.out.println("+ System: A shark has been created.");
    }

    // Getters and Setters
    public double getHealth() {
        return health;
    }
    public void setHealth(double health) {
        this.health = health;
    }
    public double getDamage() {
        return damage;
    }
    public void setDamage(double damage) {
        this.damage = damage;
    }
}