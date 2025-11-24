package br.edu.unifei.ecot12.raft;

public class Island extends Environment implements Spawn {
    private double size;
    private int structures;
    private int dangerLevel;
    private double heightVariation;

    // Implemented abstract methods
    @Override
    public void currentWeather(WeatherEnum weather) {
        this.weather = weather;
        System.out.println("+ System: Island weather changed to " + weather + ".");
    }
    @Override
    public Animal spawn() {
        Seagull seagull = new Seagull();
        this.getAnimals().add(seagull);
        System.out.println("+ System: A seagull has spawned on the island.");
        return seagull;
    }

    // Constructor
    public Island(String name, double size, int structures, int dangerLevel, double heightVariation) {
        this.setName(name);
        this.size = size;
        this.structures = structures;
        this.dangerLevel = dangerLevel;
        this.heightVariation = heightVariation;
        System.out.println("+ System: Island environment '" + name + "' created.");
    }

    // Getters and Setters
    public double getSize() {
        return size;
    }
    public void setSize(double size) {
        this.size = size;
    }
    public int getStructures() {
        return structures;
    }
    public void setStructures(int structures) {
        this.structures = structures;
    }
    public int getDangerLevel() {
        return dangerLevel;
    }
    public void setDangerLevel(int dangerLevel) {
        this.dangerLevel = dangerLevel;
    }
    public double getHeightVariation() {
        return heightVariation;
    }
    public void setHeightVariation(double heightVariation) {
        this.heightVariation = heightVariation;
    }
}