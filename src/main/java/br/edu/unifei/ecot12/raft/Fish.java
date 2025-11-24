package br.edu.unifei.ecot12.raft;

public class Fish extends Animal {
    private String species;
    private boolean canCook;

    // Constructor
    protected Fish(String species, boolean canCook) { 
        this.species = species;
        this.canCook = canCook;
        System.out.println("+ System: Fish of species '" + species + "' created.");
    }

    // Getters and Setters
    public String getSpecies() {
        return species;
    }
    public void setSpecies(String species) {
        this.species = species;
    }
    public boolean isCanCook() {
        return canCook;
    }
    public void setCanCook(boolean canCook) {
        this.canCook = canCook;
    }
}