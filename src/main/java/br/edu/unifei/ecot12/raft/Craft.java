package br.edu.unifei.ecot12.raft;

import java.util.ArrayList;
import java.util.List;

public class Craft {
    private String newItem;
    private List<Item> requiredItems = new ArrayList<>();

    // Constructor
    public Craft(String itemName, List<Item> items) {
        this.newItem = itemName;
        this.requiredItems = items;
        System.out.println("+ System: Crafting recipe created for: " + itemName);
        displayRecipe();
    }

    // Methods
    public void displayRecipe() {
        System.out.println("To craft " + newItem + ", you need:");
        for (Item item : requiredItems) {
            System.out.println("- " + item.getName());
        }
    }

    // Getters and Setters
    public String getNewItem() {
        return newItem;
    }
    public void setNewItem(String newItem) {
        this.newItem = newItem;
    }
    public List<Item> getRequiredItems() {
        return requiredItems;
    }
    public void setRequiredItems(List<Item> requiredItems) {
        this.requiredItems = requiredItems;
    }
}