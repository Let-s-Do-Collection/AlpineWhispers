package net.satisfy.alpinewhispers.core.registry;

import dev.architectury.registry.fuel.FuelRegistry;

public class FurnaceFuelRegistry {

    public static void init() {
        FuelRegistry.register(300,
                ObjectRegistry.AROLLA_PINE_TABLE.get(),
                ObjectRegistry.AROLLA_PINE_CHAIR.get(),
                ObjectRegistry.AROLLA_PINE_CABINET.get(),
                ObjectRegistry.AROLLA_PINE_WALL_CABINET.get(),
                ObjectRegistry.AROLLA_PINE_COOKING_AISLE.get(),
                ObjectRegistry.AROLLA_PINE_DRESSER.get(),
                ObjectRegistry.AROLLA_PINE_WARDROBE.get(),
                ObjectRegistry.AROLLA_PINE_SOFA.get(),
                ObjectRegistry.AROLLA_PINE_WASHBASIN.get()
        );
    }
}
