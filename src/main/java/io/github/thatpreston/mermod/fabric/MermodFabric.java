package io.github.thatpreston.mermod.fabric;

import fuzs.forgeconfigapiport.fabric.api.v5.ConfigRegistry;
import io.github.thatpreston.mermod.Mermod;
import io.github.thatpreston.mermod.config.MermodConfig;
import io.github.thatpreston.mermod.registry.RegistryHandler;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.fml.config.ModConfig;

public class MermodFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        Mermod.init();
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(output -> output.accept(RegistryHandler.SEA_NECKLACE.get()));
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(output -> {
            output.accept(RegistryHandler.SEA_CRYSTAL.get());
            output.accept(RegistryHandler.MERMAID_BRA_MODIFIER.get());
            output.accept(RegistryHandler.GLOWING_PEARL_MODIFIER.get());
            output.accept(RegistryHandler.TAIL_GRADIENT_MODIFIER.get());
            output.accept(RegistryHandler.TAIL_MOISTURIZER_MODIFIER.get());
            output.accept(RegistryHandler.MOON_ROCK_MODIFIER.get());
            output.accept(RegistryHandler.URSULA_SHELL_MODIFIER.get());
            output.accept(RegistryHandler.DEEP_SEA_CRYSTAL_MODIFIER.get());
        });
        ConfigRegistry.INSTANCE.register(Mermod.MOD_ID, ModConfig.Type.SERVER, MermodConfig.SERVER_SPEC);
        ConfigRegistry.INSTANCE.register(Mermod.MOD_ID, ModConfig.Type.CLIENT, MermodConfig.CLIENT_SPEC);
    }
}
