package br.edu.unifei.ecot12.raft;

public class Drops {
    private Item item;
    private int amount;

    // Constructor
    public Drops(Item item, int amount) {
        this.item = item;
        this.amount = amount;
        System.out.println("+ System: Drops created for item '" + item.getName() + "' with amount " + amount + ".");
    }

    // Getters and Setters
    public Item getItem() {
        return item;
    }
    public void setItem(Item item) {
        this.item = item;
    }
    public int getAmount() {
        return amount;
    }
    public void setAmount(int amount) {
        this.amount = amount;
    }
}