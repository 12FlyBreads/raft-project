package br.edu.unifei.ecot12.raft;

import java.util.ArrayList;
import java.util.List;

public class Survivor {
    private String name;
    private double health;
    private double hunger;
    private double thirst;
    private List<Item> inventory = new ArrayList<>();
    private Environment currentEnvironment;

    // Constructor
    public Survivor(String name) {
        this.name = name;
        this.health = 100.0;
        this.hunger = 100.0;
        this.thirst = 100.0;
        System.out.println("+ System: Survivor '" + name + "' created.");
    }

    // Methods
    public void getStatus(){
        System.out.println("=== " + name + " Status ===");
        System.out.println("Health: " + health);
        System.out.println("Hunger: " + hunger);
        System.out.println("Thirst: " + thirst);
        System.out.println("Current Environment: " + currentEnvironment.getName());
        System.out.println("Inventory:");
        for(Item item : inventory) {
            System.out.println("- " + item.getName());
        }
        System.out.println("=====================");
    }

    // Getters and Setters
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public double getHealth() {
        return health;
    }
    public void setHealth(double health) {
        this.health = health;
    }
    public double getHunger() {
        return hunger;
    }
    public void setHunger(double hunger) {
        this.hunger = hunger;
    }
    public double getThirst() {
        return thirst;
    }
    public void setThirst(double thirst) {
        this.thirst = thirst;
    }
    public List<Item> getInventory() {
        return inventory;
    }
    public void setInventory(List<Item> inventory) {
        this.inventory = inventory;
    }
    public Environment getCurrentEnvironment() {
        return currentEnvironment;
    }
    public void setCurrentEnvironment(Environment currentEnvironment) {
        this.currentEnvironment = currentEnvironment;
    }
}