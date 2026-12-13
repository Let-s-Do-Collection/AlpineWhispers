package net.satisfy.alpinewhispers.neoforge.core.config;

import net.neoforged.neoforge.common.ModConfigSpec;
import net.satisfy.alpinewhispers.core.config.AlpineWhispersConfig;

public final class AlpineWhispersNeoForgeConfig {
    private static final ModConfigSpec.BooleanValue ENABLE_FOG;
    private static final ModConfigSpec.IntValue FOG_STRENGTH;
    private static final ModConfigSpec.IntValue FOG_START;
    private static final ModConfigSpec.IntValue HAZE_DISTANCE;
    private static final ModConfigSpec.BooleanValue ENABLE_MORNING_MIST;
    private static final ModConfigSpec.IntValue MORNING_MIST_DISTANCE;
    private static final ModConfigSpec.BooleanValue ENABLE_NIGHT_MIST;
    private static final ModConfigSpec.IntValue NIGHT_MIST_DISTANCE;
    private static final ModConfigSpec.BooleanValue ENABLE_SNOWFALL_FOG;
    private static final ModConfigSpec.IntValue SNOWFALL_FOG_DISTANCE;
    private static final ModConfigSpec.IntValue BLIZZARD_FOG_DISTANCE;
    private static final ModConfigSpec.BooleanValue ENABLE_VALLEY_FOG;
    private static final ModConfigSpec.IntValue VALLEY_FOG_DISTANCE;
    private static final ModConfigSpec.IntValue GROVE_FOG_THICKENING;
    private static final ModConfigSpec.BooleanValue ENABLE_GROVE_SNOW;
    private static final ModConfigSpec.IntValue GROVE_SNOW_STRENGTH;
    private static final ModConfigSpec.BooleanValue ENABLE_AVALANCHES;
    private static final ModConfigSpec.BooleanValue ENABLE_GROVE_AMBIENCE;
    private static final ModConfigSpec.BooleanValue ENABLE_FALLING_NEEDLES;
    private static final ModConfigSpec.IntValue BATHTUB_FILL_DURATION;
    private static final ModConfigSpec.BooleanValue ENABLE_BATHTUB_CLEANSING;
    private static final ModConfigSpec.BooleanValue ENABLE_BATHTUB_DROWNING;
    private static final ModConfigSpec.BooleanValue ENABLE_BATHTUB_STEAM;
    private static final ModConfigSpec.BooleanValue ENABLE_TREE_LIGHTS;
    private static final ModConfigSpec.BooleanValue ENABLE_STAR_CHIME;
    private static final ModConfigSpec.IntValue REINDEER_SPAWN_WEIGHT;
    private static final ModConfigSpec.IntValue REINDEER_MIN_GROUP;
    private static final ModConfigSpec.IntValue REINDEER_MAX_GROUP;
    private static final ModConfigSpec.IntValue ALPINE_SHEEP_SPAWN_WEIGHT;
    private static final ModConfigSpec.IntValue ALPINE_SHEEP_MIN_GROUP;
    private static final ModConfigSpec.IntValue ALPINE_SHEEP_MAX_GROUP;
    private static final ModConfigSpec.BooleanValue REPLACE_VANILLA_FARM_ANIMALS;
    private static final ModConfigSpec.BooleanValue SHOW_PRIVY_INFO;
    private static final ModConfigSpec.IntValue REINDEER_DISH_NUTRITION;
    private static final ModConfigSpec.DoubleValue REINDEER_DISH_SATURATION;
    public static final ModConfigSpec COMMON;
    public static final ModConfigSpec STARTUP;

    static {
        ModConfigSpec.Builder common = new ModConfigSpec.Builder();
        ModConfigSpec.Builder startup = new ModConfigSpec.Builder();
        common.comment("Mist in snowy biomes, thicker in the morning, at night, in snowfall and in valleys.").push("Fog");
        ENABLE_FOG = common.comment("Mist hangs over snowy biomes.").define("enableFog", true);
        FOG_STRENGTH = common.comment("Overall fog strength in percent. 100 = normal, 200 doubles the thickening.").defineInRange("fogStrength", 100, 0, 200);
        FOG_START = common.comment("Where the fog starts, in percent of the render distance.").defineInRange("fogStart", 0, 0, 100);
        HAZE_DISTANCE = common.comment("How far you can see in the light haze over snowy biomes, in percent of the render distance.").defineInRange("hazeDistance", 70, 1, 100);
        ENABLE_MORNING_MIST = common.comment("Mist hangs around from late night until shortly after sunrise.").define("enableMorningMist", true);
        MORNING_MIST_DISTANCE = common.comment("How far you can see in morning mist, in percent of the render distance.").defineInRange("morningMistDistance", 40, 1, 100);
        ENABLE_NIGHT_MIST = common.comment("Cold mist settles in after dusk.").define("enableNightMist", true);
        NIGHT_MIST_DISTANCE = common.comment("How far you can see at night, in percent of the render distance.").defineInRange("nightMistDistance", 35, 1, 100);
        ENABLE_SNOWFALL_FOG = common.comment("Snowfall and blizzards swallow the view.").define("enableSnowfallFog", true);
        SNOWFALL_FOG_DISTANCE = common.comment("How far you can see in snowfall, in percent of the render distance.").defineInRange("snowfallFogDistance", 30, 1, 100);
        BLIZZARD_FOG_DISTANCE = common.comment("How far you can see in a blizzard during thunderstorms, in percent of the render distance.").defineInRange("blizzardFogDistance", 12, 1, 100);
        ENABLE_VALLEY_FOG = common.comment("Thick mist gathers in valleys and hollows at night and in the morning.").define("enableValleyFog", true);
        VALLEY_FOG_DISTANCE = common.comment("How far you can see in a misty valley, in percent of the render distance.").defineInRange("valleyFogDistance", 20, 1, 100);
        GROVE_FOG_THICKENING = common.comment("How much thicker the fog is in Groves, in percent.").defineInRange("groveFogThickening", 30, 0, 90);
        common.pop();
        common.comment("Snow, avalanches and sounds in Groves.").push("Weather");
        ENABLE_GROVE_SNOW = common.comment("Gentle snow drifts through Groves in clear weather.").define("enableGroveSnow", true);
        GROVE_SNOW_STRENGTH = common.comment("How heavy the drifting snow in Groves is, in percent of normal snowfall.").defineInRange("groveSnowStrength", 15, 1, 100);
        ENABLE_AVALANCHES = common.comment("Snow slides down steep slopes in Groves.").define("enableAvalanches", true);
        ENABLE_GROVE_AMBIENCE = common.comment("Quiet wind and distant avalanche sounds play in Groves.").define("enableGroveAmbience", true);
        ENABLE_FALLING_NEEDLES = common.comment("Needles drift down from spruce and Arolla pine leaves.").define("enableFallingNeedles", true);
        common.pop();
        common.comment("Filling, effects and steam of the bathtub.").push("Bathtub");
        BATHTUB_FILL_DURATION = common.comment("How long a bathtub takes to fill, in ticks. 20 ticks = 1 second.").defineInRange("bathtubFillDuration", 900, 20, 6000);
        ENABLE_BATHTUB_CLEANSING = common.comment("A full bathtub washes off harmful effects.").define("enableBathtubCleansing", true);
        ENABLE_BATHTUB_DROWNING = common.comment("Zombies in a full bathtub turn into Drowned.").define("enableBathtubDrowning", true);
        ENABLE_BATHTUB_STEAM = common.comment("Warm bath water steams.").define("enableBathtubSteam", true);
        common.pop();
        common.comment("Light waves and chimes of the star on top of a tree.").push("Star Topper");
        ENABLE_TREE_LIGHTS = common.comment("A star on top of a decorated tree sends waves of sparkles through its lights at night.").define("enableTreeLights", true);
        ENABLE_STAR_CHIME = common.comment("A soft chime plays with the light waves.").define("enableStarChime", true);
        common.pop();
        common.comment("Reindeer and alpine sheep in cold biomes. Changes apply after restarting the world.").push("Spawning");
        REINDEER_SPAWN_WEIGHT = common.comment("How often reindeer spawn compared to other animals. 0 = never, vanilla sheep use 12.").defineInRange("reindeerSpawnWeight", 22, 0, 100);
        REINDEER_MIN_GROUP = common.comment("Smallest number of reindeer in a herd.").defineInRange("reindeerMinGroup", 3, 1, 16);
        REINDEER_MAX_GROUP = common.comment("Largest number of reindeer in a herd.").defineInRange("reindeerMaxGroup", 5, 1, 16);
        ALPINE_SHEEP_SPAWN_WEIGHT = common.comment("How often alpine sheep spawn compared to other animals. 0 = never.").defineInRange("alpineSheepSpawnWeight", 18, 0, 100);
        ALPINE_SHEEP_MIN_GROUP = common.comment("Smallest number of alpine sheep in a flock.").defineInRange("alpineSheepMinGroup", 3, 1, 16);
        ALPINE_SHEEP_MAX_GROUP = common.comment("Largest number of alpine sheep in a flock.").defineInRange("alpineSheepMaxGroup", 5, 1, 16);
        REPLACE_VANILLA_FARM_ANIMALS = common.comment("Vanilla sheep and cows no longer spawn in these biomes.").define("replaceVanillaFarmAnimals", true);
        common.pop();
        common.comment("Info panels shown while looking at blocks. Only affects your own screen.").push("Info Tooltips");
        SHOW_PRIVY_INFO = common.comment("Shows what is in a privy while you look at it.").define("showPrivyInfo", true);
        common.pop();
        startup.comment("Hunger and saturation of the food items. Changes need a game restart.").push("Food");
        REINDEER_DISH_NUTRITION = startup.comment("Hunger points restored by each bite of Cooked Reindeer Dish. 2 points = 1 drumstick.").defineInRange("reindeerDishNutrition", 6, 0, 20);
        REINDEER_DISH_SATURATION = startup.comment("Saturation given by each bite of Cooked Reindeer Dish, multiplied with its hunger points.").defineInRange("reindeerDishSaturation", 0.8, 0.0, 2.0);
        startup.pop();
        COMMON = common.build();
        STARTUP = startup.build();
    }

    private AlpineWhispersNeoForgeConfig() {
    }

    public static void applyStartup() {
        AlpineWhispersConfig.reindeerDishNutrition = REINDEER_DISH_NUTRITION.get();
        AlpineWhispersConfig.reindeerDishSaturation = REINDEER_DISH_SATURATION.get();
    }

    public static void applyCommon() {
        AlpineWhispersConfig.fogEnabled = ENABLE_FOG.get();
        AlpineWhispersConfig.fogStrengthPercent = FOG_STRENGTH.get();
        AlpineWhispersConfig.fogStartPercent = FOG_START.get();
        AlpineWhispersConfig.fogHazeEndPercent = Math.max(HAZE_DISTANCE.get(), FOG_START.get() + 1);
        AlpineWhispersConfig.fogMorning = ENABLE_MORNING_MIST.get();
        AlpineWhispersConfig.fogMorningEndPercent = Math.max(MORNING_MIST_DISTANCE.get(), FOG_START.get() + 1);
        AlpineWhispersConfig.fogNight = ENABLE_NIGHT_MIST.get();
        AlpineWhispersConfig.fogNightEndPercent = Math.max(NIGHT_MIST_DISTANCE.get(), FOG_START.get() + 1);
        AlpineWhispersConfig.fogSnowfall = ENABLE_SNOWFALL_FOG.get();
        AlpineWhispersConfig.fogSnowfallEndPercent = Math.max(SNOWFALL_FOG_DISTANCE.get(), FOG_START.get() + 1);
        AlpineWhispersConfig.fogBlizzardEndPercent = Math.max(BLIZZARD_FOG_DISTANCE.get(), FOG_START.get() + 1);
        AlpineWhispersConfig.fogHollows = ENABLE_VALLEY_FOG.get();
        AlpineWhispersConfig.fogHollowEndPercent = Math.max(VALLEY_FOG_DISTANCE.get(), FOG_START.get() + 1);
        AlpineWhispersConfig.fogGroveThickeningPercent = GROVE_FOG_THICKENING.get();
        AlpineWhispersConfig.groveSnowEnabled = ENABLE_GROVE_SNOW.get();
        AlpineWhispersConfig.groveSnowStrength = GROVE_SNOW_STRENGTH.get();
        AlpineWhispersConfig.avalanchesEnabled = ENABLE_AVALANCHES.get();
        AlpineWhispersConfig.groveAmbienceEnabled = ENABLE_GROVE_AMBIENCE.get();
        AlpineWhispersConfig.fallingNeedlesEnabled = ENABLE_FALLING_NEEDLES.get();
        AlpineWhispersConfig.bathtubFillDuration = BATHTUB_FILL_DURATION.get();
        AlpineWhispersConfig.bathtubCleansesEffects = ENABLE_BATHTUB_CLEANSING.get();
        AlpineWhispersConfig.bathtubDrownsZombies = ENABLE_BATHTUB_DROWNING.get();
        AlpineWhispersConfig.bathtubSteam = ENABLE_BATHTUB_STEAM.get();
        AlpineWhispersConfig.starTreeLights = ENABLE_TREE_LIGHTS.get();
        AlpineWhispersConfig.starChime = ENABLE_STAR_CHIME.get();
        AlpineWhispersConfig.reindeerSpawnWeight = REINDEER_SPAWN_WEIGHT.get();
        AlpineWhispersConfig.reindeerMinGroup = REINDEER_MIN_GROUP.get();
        AlpineWhispersConfig.reindeerMaxGroup = Math.max(REINDEER_MAX_GROUP.get(), REINDEER_MIN_GROUP.get());
        AlpineWhispersConfig.alpineSheepSpawnWeight = ALPINE_SHEEP_SPAWN_WEIGHT.get();
        AlpineWhispersConfig.alpineSheepMinGroup = ALPINE_SHEEP_MIN_GROUP.get();
        AlpineWhispersConfig.alpineSheepMaxGroup = Math.max(ALPINE_SHEEP_MAX_GROUP.get(), ALPINE_SHEEP_MIN_GROUP.get());
        AlpineWhispersConfig.replaceVanillaFarmAnimals = REPLACE_VANILLA_FARM_ANIMALS.get();
        AlpineWhispersConfig.showPrivyInfo = SHOW_PRIVY_INFO.get();
    }
}
