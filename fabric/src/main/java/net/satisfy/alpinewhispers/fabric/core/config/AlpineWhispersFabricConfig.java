package net.satisfy.alpinewhispers.fabric.core.config;

import me.shedaniel.autoconfig.ConfigData;
import me.shedaniel.autoconfig.annotation.Config;
import me.shedaniel.autoconfig.annotation.ConfigEntry;
import net.satisfy.alpinewhispers.core.config.AlpineWhispersConfig;

@Config(name = "alpinewhispers")
@Config.Gui.Background("minecraft:textures/block/powder_snow.png")
public class AlpineWhispersFabricConfig implements ConfigData {
    @ConfigEntry.Gui.CollapsibleObject
    @ConfigEntry.Gui.Tooltip
    public FogSettings fog = new FogSettings();

    @ConfigEntry.Gui.CollapsibleObject
    @ConfigEntry.Gui.Tooltip
    public WeatherSettings weather = new WeatherSettings();

    @ConfigEntry.Gui.CollapsibleObject
    @ConfigEntry.Gui.Tooltip
    public BathtubSettings bathtub = new BathtubSettings();

    @ConfigEntry.Gui.CollapsibleObject
    @ConfigEntry.Gui.Tooltip
    public StarTopperSettings starTopper = new StarTopperSettings();

    @ConfigEntry.Gui.CollapsibleObject
    @ConfigEntry.Gui.Tooltip
    public SpawningSettings spawning = new SpawningSettings();

    @ConfigEntry.Gui.CollapsibleObject
    @ConfigEntry.Gui.Tooltip
    public InfoTooltipsSettings infoTooltips = new InfoTooltipsSettings();

    @ConfigEntry.Gui.CollapsibleObject
    @ConfigEntry.Gui.Tooltip
    public FoodSettings food = new FoodSettings();

    public static class FogSettings {
        @ConfigEntry.Gui.Tooltip
        public boolean enableFog = true;
        @ConfigEntry.Gui.Tooltip
        @ConfigEntry.BoundedDiscrete(min = 0, max = 200)
        public int fogStrength = 100;
        @ConfigEntry.Gui.Tooltip
        @ConfigEntry.BoundedDiscrete(min = 0, max = 100)
        public int fogStart = 0;
        @ConfigEntry.Gui.Tooltip
        @ConfigEntry.BoundedDiscrete(min = 1, max = 100)
        public int hazeDistance = 70;
        @ConfigEntry.Gui.Tooltip
        public boolean enableMorningMist = true;
        @ConfigEntry.Gui.Tooltip
        @ConfigEntry.BoundedDiscrete(min = 1, max = 100)
        public int morningMistDistance = 40;
        @ConfigEntry.Gui.Tooltip
        public boolean enableNightMist = true;
        @ConfigEntry.Gui.Tooltip
        @ConfigEntry.BoundedDiscrete(min = 1, max = 100)
        public int nightMistDistance = 35;
        @ConfigEntry.Gui.Tooltip
        public boolean enableSnowfallFog = true;
        @ConfigEntry.Gui.Tooltip
        @ConfigEntry.BoundedDiscrete(min = 1, max = 100)
        public int snowfallFogDistance = 30;
        @ConfigEntry.Gui.Tooltip
        @ConfigEntry.BoundedDiscrete(min = 1, max = 100)
        public int blizzardFogDistance = 12;
        @ConfigEntry.Gui.Tooltip
        public boolean enableValleyFog = true;
        @ConfigEntry.Gui.Tooltip
        @ConfigEntry.BoundedDiscrete(min = 1, max = 100)
        public int valleyFogDistance = 20;
        @ConfigEntry.Gui.Tooltip
        @ConfigEntry.BoundedDiscrete(min = 0, max = 90)
        public int groveFogThickening = 30;
    }

    public static class WeatherSettings {
        @ConfigEntry.Gui.Tooltip
        public boolean enableGroveSnow = true;
        @ConfigEntry.Gui.Tooltip
        @ConfigEntry.BoundedDiscrete(min = 1, max = 100)
        public int groveSnowStrength = 15;
        @ConfigEntry.Gui.Tooltip
        public boolean enableAvalanches = true;
        @ConfigEntry.Gui.Tooltip
        public boolean enableGroveAmbience = true;
        @ConfigEntry.Gui.Tooltip
        public boolean enableFallingNeedles = true;
    }

    public static class BathtubSettings {
        @ConfigEntry.Gui.Tooltip
        @ConfigEntry.BoundedDiscrete(min = 20, max = 6000)
        public int bathtubFillDuration = 900;
        @ConfigEntry.Gui.Tooltip
        public boolean enableBathtubCleansing = true;
        @ConfigEntry.Gui.Tooltip
        public boolean enableBathtubDrowning = true;
        @ConfigEntry.Gui.Tooltip
        public boolean enableBathtubSteam = true;
    }

    public static class StarTopperSettings {
        @ConfigEntry.Gui.Tooltip
        public boolean enableTreeLights = true;
        @ConfigEntry.Gui.Tooltip
        public boolean enableStarChime = true;
    }

    public static class SpawningSettings {
        @ConfigEntry.Gui.Tooltip
        @ConfigEntry.BoundedDiscrete(min = 0, max = 100)
        public int reindeerSpawnWeight = 22;
        @ConfigEntry.Gui.Tooltip
        @ConfigEntry.BoundedDiscrete(min = 1, max = 16)
        public int reindeerMinGroup = 3;
        @ConfigEntry.Gui.Tooltip
        @ConfigEntry.BoundedDiscrete(min = 1, max = 16)
        public int reindeerMaxGroup = 5;
        @ConfigEntry.Gui.Tooltip
        @ConfigEntry.BoundedDiscrete(min = 0, max = 100)
        public int alpineSheepSpawnWeight = 18;
        @ConfigEntry.Gui.Tooltip
        @ConfigEntry.BoundedDiscrete(min = 1, max = 16)
        public int alpineSheepMinGroup = 3;
        @ConfigEntry.Gui.Tooltip
        @ConfigEntry.BoundedDiscrete(min = 1, max = 16)
        public int alpineSheepMaxGroup = 5;
        @ConfigEntry.Gui.Tooltip
        public boolean replaceVanillaFarmAnimals = true;
    }

    public static class InfoTooltipsSettings {
        @ConfigEntry.Gui.Tooltip
        public boolean showPrivyInfo = true;
    }

    public static class FoodSettings {
        @ConfigEntry.Gui.Tooltip
        @ConfigEntry.BoundedDiscrete(min = 0, max = 20)
        public int reindeerDishNutrition = 6;
        @ConfigEntry.Gui.Tooltip
        public float reindeerDishSaturation = 0.8f;
    }

    @Override
    public void validatePostLoad() {
        food.reindeerDishSaturation = Math.max(0.0f, Math.min(2.0f, food.reindeerDishSaturation));
    }

    public void apply() {
        AlpineWhispersConfig.fogEnabled = fog.enableFog;
        AlpineWhispersConfig.fogStrengthPercent = fog.fogStrength;
        AlpineWhispersConfig.fogStartPercent = fog.fogStart;
        AlpineWhispersConfig.fogHazeEndPercent = Math.max(fog.hazeDistance, fog.fogStart + 1);
        AlpineWhispersConfig.fogMorning = fog.enableMorningMist;
        AlpineWhispersConfig.fogMorningEndPercent = Math.max(fog.morningMistDistance, fog.fogStart + 1);
        AlpineWhispersConfig.fogNight = fog.enableNightMist;
        AlpineWhispersConfig.fogNightEndPercent = Math.max(fog.nightMistDistance, fog.fogStart + 1);
        AlpineWhispersConfig.fogSnowfall = fog.enableSnowfallFog;
        AlpineWhispersConfig.fogSnowfallEndPercent = Math.max(fog.snowfallFogDistance, fog.fogStart + 1);
        AlpineWhispersConfig.fogBlizzardEndPercent = Math.max(fog.blizzardFogDistance, fog.fogStart + 1);
        AlpineWhispersConfig.fogHollows = fog.enableValleyFog;
        AlpineWhispersConfig.fogHollowEndPercent = Math.max(fog.valleyFogDistance, fog.fogStart + 1);
        AlpineWhispersConfig.fogGroveThickeningPercent = fog.groveFogThickening;
        AlpineWhispersConfig.groveSnowEnabled = weather.enableGroveSnow;
        AlpineWhispersConfig.groveSnowStrength = weather.groveSnowStrength;
        AlpineWhispersConfig.avalanchesEnabled = weather.enableAvalanches;
        AlpineWhispersConfig.groveAmbienceEnabled = weather.enableGroveAmbience;
        AlpineWhispersConfig.fallingNeedlesEnabled = weather.enableFallingNeedles;
        AlpineWhispersConfig.bathtubFillDuration = bathtub.bathtubFillDuration;
        AlpineWhispersConfig.bathtubCleansesEffects = bathtub.enableBathtubCleansing;
        AlpineWhispersConfig.bathtubDrownsZombies = bathtub.enableBathtubDrowning;
        AlpineWhispersConfig.bathtubSteam = bathtub.enableBathtubSteam;
        AlpineWhispersConfig.starTreeLights = starTopper.enableTreeLights;
        AlpineWhispersConfig.starChime = starTopper.enableStarChime;
        AlpineWhispersConfig.reindeerSpawnWeight = spawning.reindeerSpawnWeight;
        AlpineWhispersConfig.reindeerMinGroup = spawning.reindeerMinGroup;
        AlpineWhispersConfig.reindeerMaxGroup = Math.max(spawning.reindeerMaxGroup, spawning.reindeerMinGroup);
        AlpineWhispersConfig.alpineSheepSpawnWeight = spawning.alpineSheepSpawnWeight;
        AlpineWhispersConfig.alpineSheepMinGroup = spawning.alpineSheepMinGroup;
        AlpineWhispersConfig.alpineSheepMaxGroup = Math.max(spawning.alpineSheepMaxGroup, spawning.alpineSheepMinGroup);
        AlpineWhispersConfig.replaceVanillaFarmAnimals = spawning.replaceVanillaFarmAnimals;
        AlpineWhispersConfig.showPrivyInfo = infoTooltips.showPrivyInfo;
        AlpineWhispersConfig.reindeerDishNutrition = food.reindeerDishNutrition;
        AlpineWhispersConfig.reindeerDishSaturation = food.reindeerDishSaturation;
    }
}
