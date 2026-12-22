package net.satisfy.alpinewhispers.client;

import net.satisfy.foundation.client.creative.CreativeTabTooltips;
import net.satisfy.foundation.rarity.FoundationRarity;
import net.satisfy.alpinewhispers.core.registry.TabRegistry;
import dev.architectury.registry.client.level.entity.EntityModelLayerRegistry;
import dev.architectury.registry.client.level.entity.EntityRendererRegistry;
import dev.architectury.registry.client.rendering.BlockEntityRendererRegistry;
import dev.architectury.registry.client.rendering.RenderTypeRegistry;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.RenderType;
import net.satisfy.alpinewhispers.client.model.armor.WinterHatModel;
import net.satisfy.alpinewhispers.client.model.entity.AlpineSheepModel;
import net.satisfy.alpinewhispers.client.model.entity.ReindeerModel;
import net.satisfy.alpinewhispers.client.renderer.block.*;
import net.satisfy.alpinewhispers.client.renderer.entity.AlpineSheepRenderer;
import net.satisfy.alpinewhispers.client.renderer.entity.ReindeerRenderer;
import net.satisfy.alpinewhispers.client.fog.SnowFog;
import net.satisfy.alpinewhispers.client.renderer.model.BathtubModel;
import net.satisfy.alpinewhispers.client.overlay.PrivyInfoProvider;
import net.satisfy.alpinewhispers.client.weather.FallingNeedles;
import net.satisfy.alpinewhispers.client.weather.GroveSnowWeather;
import net.satisfy.alpinewhispers.core.registry.EntityTypeRegistry;

import static net.satisfy.alpinewhispers.core.registry.ObjectRegistry.*;
import net.satisfy.foundation.client.mimic.MimicModels;
import net.satisfy.foundation.client.render.WardrobeRenderer;
import net.satisfy.foundation.tooltip.InfoTooltip;
import net.satisfy.foundation.overlay.BlockInfoOverlay;

@Environment(EnvType.CLIENT)
public class AlpineWhispersClient {
    private static boolean mimicModelsRegistered;


    public static void onInitializeClient() {
        CreativeTabTooltips.register(TabRegistry.ALPINEWHISPERS_TAB.getKey(), FoundationRarity.solid("alpinewhispers:frost", 0xA8D8E8));
        RenderTypeRegistry.register(RenderType.cutout(), COOKED_REINDEER_DISH_BLOCK.get(), HOMESPUN_CARPET.get(), TREE_BAUBLES.get(), SNOW_GLOBE.get(), ICICLES.get(), HOARFROST_GRASS.get(), TALL_HOARFROST_GRASS.get(), CHRISTMAS_ROSE.get(), POTTED_CHRISTMAS_ROSE.get() ,SNOW_GENTIAN.get(), POTTED_SNOW_GENTIAN.get() ,AROLLA_PINE_SAPLING.get(), POTTED_AROLLA_PINE_SAPLING.get(), STAR_TOPPER.get(), GARLAND.get(), CANDLE_WREATH.get(), WALL_WREATH.get(), FAIRY_LIGHTS.get(), AROLLA_PINE_WARDROBE.get(), AROLLA_PINE_SINK.get(), AROLLA_PINE_WASHBASIN.get(), AROLLA_PINE_BATHTUB.get(), AROLLA_PINE_TABLE.get(), AROLLA_PINE_CHAIR.get(), AROLLA_PINE_SOFA.get(), FIREPLACE_CORNICE.get(), AROLLA_PINE_WINDOW.get(), AROLLA_PINE_WINDOW_PANE.get(), AROLLA_PINE_DOOR.get(), AROLLA_PINE_TRAPDOOR.get());

        registerBlockEntityRenderer();
        GroveSnowWeather.init();
        FallingNeedles.init();
        SnowFog.init();
        BlockInfoOverlay.init();
        BlockInfoOverlay.registerProvider(new PrivyInfoProvider());
        InfoTooltip.of(AROLLA_PINE_SINK.get()).details(2).register();
        InfoTooltip.of(AROLLA_PINE_WASHBASIN.get()).details(2).register();
        InfoTooltip.of(AROLLA_PINE_WARDROBE.get()).details(2).register();
    }

    private static void registerMimicModels() {
        if (mimicModelsRegistered) {
            return;
        }
        mimicModelsRegistered = true;
        MimicModels.retexture(MimicModels.tintIndex(1), FIREPLACE_CORNICE);
    }

    public static void registerEntityRenderers() {
        EntityRendererRegistry.register(EntityTypeRegistry.REINDEER_ENTITY, ReindeerRenderer::new);
        EntityRendererRegistry.register(EntityTypeRegistry.ALPINE_SHEEP_ENTITY, AlpineSheepRenderer::new);
    }

    public static void preInitClient() {
        registerMimicModels();
        registerEntityRenderers();
        registerEntityModelLayer();
    }

    public static void registerEntityModelLayer() {
        EntityModelLayerRegistry.register(WinterHatModel.LAYER_LOCATION, WinterHatModel::createBodyLayer);
        EntityModelLayerRegistry.register(BathtubModel.LAYER_LOCATION, BathtubModel::getTexturedModelData);
        EntityModelLayerRegistry.register(ReindeerModel.LAYER_LOCATION, ReindeerModel::getTexturedModelData);
        EntityModelLayerRegistry.register(AlpineSheepModel.LAYER_LOCATION, AlpineSheepModel::getTexturedModelData);
    }

    public static void registerBlockEntityRenderer() {
        BlockEntityRendererRegistry.register(EntityTypeRegistry.TREE_BAUBLES_BLOCK_ENTITY.get(), ctx -> new TreeBaublesRenderer());
        BlockEntityRendererRegistry.register(EntityTypeRegistry.BATHTUB_BLOCK_ENTITY.get(), BathtubRenderer::new);
        BlockEntityRendererRegistry.register(EntityTypeRegistry.WARDROBE_BLOCK_ENTITY.get(), WardrobeRenderer::new);
        BlockEntityRendererRegistry.register(EntityTypeRegistry.STAR_TOPPER_BLOCK_ENTITY.get(), StarTopperRenderer::new);
    }
}
