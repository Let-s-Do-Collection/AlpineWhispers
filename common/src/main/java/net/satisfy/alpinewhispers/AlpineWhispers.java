package net.satisfy.alpinewhispers;

import dev.architectury.event.events.common.LifecycleEvent;
import dev.architectury.hooks.item.tool.AxeItemHooks;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.satisfy.alpinewhispers.core.registry.*;
import net.satisfy.foundation.rarity.FoundationRarities;
import net.satisfy.foundation.rarity.FoundationRarity;

public class AlpineWhispers {
    public static final String MOD_ID = "alpinewhispers";

    public static ResourceLocation identifier(String name) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, name);
    }

    public static void init() {
        CompostableRegistry.init();
        ObjectRegistry.init();
        EntityTypeRegistry.init();
        TabRegistry.init();
        SoundEventRegistry.init();
        ParticleTypeRegistry.init();
        PlacerTypeRegistry.init();
        LifecycleEvent.SETUP.register(AlpineWhispers::registerRarities);
    }

    public static void commonInit() {
        FlammableBlockRegistry.init();
        FurnaceFuelRegistry.init();
        AxeItemHooks.addStrippable(ObjectRegistry.AROLLA_PINE_LOG.get(), ObjectRegistry.STRIPPED_AROLLA_PINE_LOG.get());
        AxeItemHooks.addStrippable(ObjectRegistry.AROLLA_PINE_WOOD.get(), ObjectRegistry.STRIPPED_AROLLA_PINE_WOOD.get());
    }

    private static void registerRarities() {
        registerRarity(FoundationRarity.UNCOMMON,
                ObjectRegistry.AROLLA_PINE_BED, ObjectRegistry.AROLLA_PINE_SOFA, ObjectRegistry.AROLLA_PINE_DRESSER, ObjectRegistry.AROLLA_PINE_SINK,
                ObjectRegistry.AROLLA_PINE_WASHBASIN, ObjectRegistry.AROLLA_PINE_CABINET, ObjectRegistry.AROLLA_PINE_COOKING_AISLE, ObjectRegistry.AROLLA_PINE_WALL_CABINET,
                ObjectRegistry.AROLLA_PINE_SMOKER, ObjectRegistry.AROLLA_PINE_WARDROBE, ObjectRegistry.AROLLA_PINE_PRIVY, ObjectRegistry.AROLLA_PINE_TABLE,
                ObjectRegistry.AROLLA_PINE_CHAIR, ObjectRegistry.FIREPLACE_CORNICE, ObjectRegistry.CANDLE_WREATH, ObjectRegistry.WALL_WREATH,
                ObjectRegistry.FAIRY_LIGHTS, ObjectRegistry.GARLAND, ObjectRegistry.TREE_BAUBLES_ITEM, ObjectRegistry.SNOW_GENTIAN, ObjectRegistry.CHRISTMAS_ROSE,
                ObjectRegistry.COOKED_REINDEER, ObjectRegistry.BREAD_ON_A_STICK);
        registerRarity(FoundationRarity.RARE,
                ObjectRegistry.AROLLA_PINE_BATHTUB, ObjectRegistry.SNOW_GLOBE, ObjectRegistry.WINTER_HAT);
        registerRarity(FoundationRarity.EPIC,
                ObjectRegistry.COOKED_REINDEER_DISH, ObjectRegistry.WINTER_MAGIC_MUSIC_DISC);
        registerRarity(FoundationRarity.LEGENDARY, ObjectRegistry.STAR_TOPPER);
        for (Item item : BuiltInRegistries.ITEM) {
            if (MOD_ID.equals(BuiltInRegistries.ITEM.getKey(item).getNamespace()) && FoundationRarities.get(new ItemStack(item)) == null) {
                FoundationRarities.register(item, FoundationRarity.COMMON);
            }
        }
    }

    @SafeVarargs
    private static void registerRarity(FoundationRarity rarity, RegistrySupplier<? extends ItemLike>... entries) {
        for (RegistrySupplier<? extends ItemLike> entry : entries) {
            FoundationRarities.register(entry.get(), rarity);
        }
    }
}
