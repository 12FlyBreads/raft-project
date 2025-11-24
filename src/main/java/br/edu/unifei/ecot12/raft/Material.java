package br.edu.unifei.ecot12.raft;

public class Material extends Item {
    private boolean dropped;

    // Constructor
    public Material(String name, int stackSize, boolean dropped) {
        super(name, stackSize);
        this.dropped = dropped;
        System.out.println("+ System: Material '" + name + "' created.");
    }

    // Getters and Setters
    public boolean isDropped() {
        return dropped;
    }
    public void setDropped(boolean dropped) {
        this.dropped = dropped;
    }
}
