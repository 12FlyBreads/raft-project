package br.edu.unifei.ecot12.raft;

import java.util.ArrayList;
import java.util.List;

public abstract class Environment {
    private String name;
    protected WeatherEnum weather;
    private List<Animal> animals = new ArrayList<>();

    // Abstract Method
    public abstract void currentWeather(WeatherEnum weather);

    // Methods
    public void listAnimals() {
        System.out.println("=== Animals in " + name + " ===");
        for (Animal animal : animals) {
            System.out.println("- " + animal.getClass().getSimpleName());
        }
        System.out.println("=========================");
    }

    // Getters and Setters
    public WeatherEnum getWeather() {
        return weather;
    }
    public void setWeather(WeatherEnum weather) {
        this.weather = weather;
    }
    public List<Animal> getAnimals() {
        return animals;
    }
    public void setAnimals(List<Animal> animals) {
        this.animals = animals;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
}