package br.edu.unifei.ecot12.raft;

public class Weapon extends Tool {
    private double damage;
    private String weaponType;

    // Constructor
    public Weapon(String name, int stackSize, int durability, double damage, String weaponType) {
        super(name, stackSize, durability);
        this.damage = damage;
        this.weaponType = weaponType;
        System.out.println("+ System: " + weaponType + " Weapon item '" + name + "' created.");
    }

    // Getters and Setters
    public double getDamage() {
        return damage;
    }
    public void setDamage(double damage) {
        this.damage = damage;
    }
    public String getWeaponType() {
        return weaponType;
    }
    public void setWeaponType(String weaponType) {
        this.weaponType = weaponType;
    }
}

