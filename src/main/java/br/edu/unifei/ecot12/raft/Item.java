package br.edu.unifei.ecot12.raft;

public abstract class Item {
    private String name;
    private int stackSize;

    // Constructor
    public Item(String name, int stackSize) {
        this.name = name;
        this.stackSize = stackSize;
        System.out.println("+ System: Item '" + name + "' created.");
    }

    // Getters and Setters
    public String getName() {
        return name;
    }
    public int getStackSize() {
        return stackSize;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setStackSize(int stackSize) {
        this.stackSize = stackSize;
    }
}