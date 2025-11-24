package br.edu.unifei.ecot12.raft;

public class Dishes extends Sustenance {
    private double cookingTime;

    // Constructor
    public Dishes(String name, int stackSize, double hungerRestoration, double thirstRestoration, boolean raw, double cookingTime) {
        super(name, stackSize, hungerRestoration, thirstRestoration, raw);
        this.cookingTime = cookingTime;
        System.out.println("+ System: Dishes item '" + name + "' created.");
    }

    // Getters and Setters
    public double getCookingTime() {
        return cookingTime;
    }
    public void setCookingTime(double cookingTime) {
        this.cookingTime = cookingTime;
    }
}
