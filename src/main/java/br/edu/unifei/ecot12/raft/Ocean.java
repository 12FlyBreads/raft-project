package br.edu.unifei.ecot12.raft;

public class Ocean extends Environment implements Spawn {
    private DirectionEnum currentDirection;
    private double waveStrength;

    // Implementation of abstract methods
    @Override
    public void currentWeather(WeatherEnum weather) {
        this.weather = weather;
        if (weather == WeatherEnum.BIG_WAVES) {
            this.waveStrength = 10.0;
        } else {
            this.waveStrength = 2.0;
        }
        System.out.println("+ System: Ocean weather changed to " + weather + ". Wave strength is now " + waveStrength + ".");
    }
    @Override
    public Animal spawn() {
        Shark shark = new Shark();
        this.getAnimals().add(shark);
        System.out.println("+ System: A shark has spawned in the ocean.");
        return shark;
    }

    // Constructor
    public Ocean(String name) {
        this.setName(name);
        this.currentDirection = DirectionEnum.NORTH;
        this.waveStrength = 2.0;
        System.out.println("+ System: Ocean environment '" + name + "' created.");
    }

    // Getters and Setters
    public DirectionEnum getCurrentDirection() {
        return currentDirection;
    }
    public void setCurrentDirection(DirectionEnum currentDirection) {
        this.currentDirection = currentDirection;
    }
    public double getWaveStrength() {
        return waveStrength;
    }
    public void setWaveStrength(double waveStrength) {
        this.waveStrength = waveStrength;
    }
}