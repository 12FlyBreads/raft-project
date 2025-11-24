package br.edu.unifei.ecot12.raft;

public class RareFish extends Fish {
    private String rarityLevel;
    private int tradeCoins;

    // Constructor
    public RareFish(String species, boolean canCook, String rarityLevel, int tradeCoins) {
        super(species, canCook);
        this.rarityLevel = rarityLevel;
        this.tradeCoins = tradeCoins;
        System.out.println("+ System: RareFish of species '" + species + "' with rarity level '" + rarityLevel + "' created.");
    }

    // Getters and Setters
    public String getRarityLevel() {
        return rarityLevel;
    }
    public void setRarityLevel(String rarityLevel) {
        this.rarityLevel = rarityLevel;
    }
    public int getTradeCoins() {
        return tradeCoins;
    }
    public void setTradeCoins(int tradeCoins) {
        this.tradeCoins = tradeCoins;
    }
}