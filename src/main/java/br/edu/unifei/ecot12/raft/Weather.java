package br.edu.unifei.ecot12.raft;

import java.util.ArrayList;
import java.util.List;

public class Weather {
    private WeatherEnum weather;
    private double duration;
    private String effect;
    private List<Environment> environments = new ArrayList<>();

    // Observer Pattern Method
    public void notification(WeatherEnum weather) {
        for (Environment env : environments) {
            env.currentWeather(weather);
        }
    }

    // Getters and Setters
    public WeatherEnum getWeather() {
        return weather;
    }
    public void setWeather(WeatherEnum weather) {
        System.out.println("=> " + weather + " WEATHER.");
        this.weather = weather;
        notification(weather); // Notify environments of weather change
    }
    public double getDuration() {
        return duration;
    }
    public void setDuration(double duration) {
        this.duration = duration;
    }
    public String getEffect() {
        return effect;
    }
    public void setEffect(String effect) {
        this.effect = effect;
    }
    public List<Environment> getEnvironments() {
        return environments;
    }
    public void setEnvironments(List<Environment> environments) {
        this.environments = environments;
    }
}