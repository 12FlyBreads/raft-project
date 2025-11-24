package br.edu.unifei.ecot12.raft;

import java.util.List;

public class Pufferfish extends Animal {
    private double health;
    private double poisonDamage;
    private double explosionDamage;

    // Constructor
    public Pufferfish() {
        this.health = 40.0;
        this.poisonDamage = 10.0;
        this.explosionDamage = 20.0;
        this.setBiome("Ocean");
        this.setDrops(List.of(new Drops(new Material("Explosive Goo", 20, false), 2)));
        System.out.println("+ System: Pufferfish created.");
    }

    // Getters and Setters
    public double getHealth() {
        return health;
    }
    public void setHealth(double health) {
        this.health = health;
    }
    public double getPoisonDamage() {
        return poisonDamage;
    }
    public void setPoisonDamage(double poisonDamage) {
        this.poisonDamage = poisonDamage;
    }
    public double getExplosionDamage() {
        return explosionDamage;
    }
    public void setExplosionDamage(double explosionDamage) {
        this.explosionDamage = explosionDamage;
    }
}