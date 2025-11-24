package br.edu.unifei.ecot12.raft;

public class Sustenance extends Item {
    private double hungerRestoration;
    private double thirstRestoration;
    private boolean raw;

    // Constructor
    public Sustenance(String name, int stackSize, double hungerRestoration, double thirstRestoration, boolean raw) {
        super(name, stackSize);
        this.hungerRestoration = hungerRestoration;
        this.thirstRestoration = thirstRestoration;
        this.raw = raw;
        System.out.println("+ System: Sustenance item '" + name + "' created.");
    }

    // Getters and Setters
    public double getHungerRestoration() {
        return hungerRestoration;
    }
    public void setHungerRestoration(double hungerRestoration) {
        this.hungerRestoration = hungerRestoration;
    }
    public double getThirstRestoration() {
        return thirstRestoration;
    }
    public void setThirstRestoration(double thirstRestoration) {
        this.thirstRestoration = thirstRestoration;
    }
    public boolean isRaw() {
        return raw;
    }
    public void setRaw(boolean raw) {
        this.raw = raw;
    }
}