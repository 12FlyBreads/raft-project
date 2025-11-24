package br.edu.unifei.ecot12.raft;

public class Tool extends Item {
    private int durability;
    
    // Constructor
    public Tool(String name, int stackSize, int durability) {
        super(name, stackSize);
        this.durability = durability;
        System.out.println("+ System: Tool item '" + name + "' created.");
    }

    // Getters and Setters
    public int getDurability() {
        return durability;
    }
    public void setDurability(int durability) {
        this.durability = durability;
    }
}