package net.satisfy.alpinewhispers.fabric.core.config;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import me.shedaniel.autoconfig.AutoConfig;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.satisfy.alpinewhispers.AlpineWhispers;
import net.satisfy.foundation.client.gui.LetsDoConfigScreen;

@Environment(EnvType.CLIENT)
public class ModMenu implements ModMenuApi {
    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        return parent -> new LetsDoConfigScreen(parent, AlpineWhispers.MOD_ID, screen -> AutoConfig.getConfigScreen(AlpineWhispersFabricConfig.class, screen).get());
    }
}
