import java.util.List;

import br.edu.unifei.ecot12.raft.*;

public class Main {
    public static void main(String[] args) {
        // Example usage
        // Iniatize world progress
        Progress worldProgress = Progress.getProgress();
        System.out.println(" ");
        // Create environments
        Raft raft_1 = new Raft("Raft");
        Ocean ocean_1 = new Ocean("Ocean");
        Weather weather = new Weather();
        weather.getEnvironments().add(raft_1);
        weather.getEnvironments().add(ocean_1);
        System.out.println(" ");
        // Set initial weather
        weather.setWeather(WeatherEnum.DEFAULT);
        System.out.println(" ");
        // Create Survivor
        Survivor player_1 = new Survivor("Artur");
        player_1.setCurrentEnvironment(raft_1);
        player_1.getStatus();
        System.out.println(" ");
        // Spawns animal using Factory Method
        Animal shark_1 = ocean_1.spawn();
        Shark shark = (Shark) shark_1;
        shark.listDrops();
        System.out.println(" ");
        // Creating materials
        Material wood = new Material("Plank", 20, true);
        Material plastic = new Material("Plastic", 20, true);
        player_1.getInventory().add(wood);
        player_1.getInventory().add(plastic);
        player_1.getStatus();
        System.out.println(" ");
        // Crafting recipe unlocked
        Craft hook = new Craft("Plastic Hook", List.of(plastic, wood));
        Craft spear = new Craft("Wooden Spear", List.of(wood, new Material("Rope", 20, true)));
        Weapon woodenSpear = new Weapon("Wooden Spear", 1, 20, 5.0, "Melee");
        player_1.getInventory().add(woodenSpear);
        System.out.println(" ");
        // New Foundation created
        Foundation foundation_2 = new Foundation("Square", "Wood", 100);
        raft_1.getFoundations().add(foundation_2);
        raft_1.listFoundations();
        System.out.println(" ");
        // New Island created
        Island island_1 = new Island("Mysterious Island", 500.0, 3, 2, 50.0);
        weather.getEnvironments().add(island_1);
        System.out.println(" ");
        // Change player's environment
        player_1.setCurrentEnvironment(island_1);
        player_1.getStatus();
        System.out.println(" ");
        // New Animal spawned on Island
        Animal seagull = island_1.spawn();
        Seagull seagull_1 = (Seagull) seagull;
        seagull_1.listDrops();
        System.out.println(" ");
        // New Fish spawned in Ocean
        Pufferfish pufferfish_1 = new Pufferfish();
        ocean_1.getAnimals().add(pufferfish_1);
        RareFish rareFish_1 = new RareFish("Netnibbler", false, "Simple", 1);
        ocean_1.getAnimals().add(rareFish_1);
        System.out.println(" ");
        // List enviroment's animals
        ocean_1.listAnimals();
        island_1.listAnimals();
        System.out.println(" ");
        // Change weather
        weather.setWeather(WeatherEnum.BIG_WAVES);
        System.out.println(" ");
        // Update world progress
        worldProgress.newDay();
        worldProgress.newAchievement("Begginer Survivor!");
        worldProgress = worldProgress.getProgress();
    }
}
