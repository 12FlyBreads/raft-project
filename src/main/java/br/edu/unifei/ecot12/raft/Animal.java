package br.edu.unifei.ecot12.raft;

import java.util.ArrayList;
import java.util.List;

public abstract class Animal {
    private String biome;
    private List<Drops> drops = new ArrayList<>();
    
    // Methods
    public void listDrops() {
        System.out.println("=== Possible Drops from " + this.getClass().getSimpleName() + " ===");
        for (Drops drop : drops) {
            System.out.println("- " + drop.getItem().getName() + " (Amount: " + drop.getAmount() + ")");
        }
        System.out.println("=========================================");
    }

    // Getters and Setters
    public String getBiome() {
        return biome;
    }
    public void setBiome(String biome) {
        this.biome = biome;
    }
    public List<Drops> getDrops() {
        return drops;
    }
    public void setDrops(List<Drops> drops) {
        this.drops = drops;
    }
}
