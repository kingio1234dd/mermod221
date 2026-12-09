package io.github.thatpreston.mermod.fabric;

import io.github.thatpreston.mermod.MermodClient;
import io.github.thatpreston.mermod.client.render.TailRenderLayer;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.LivingEntityRenderLayerRegistrationCallback;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;

public class MermodFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        MermodClient.init();
        LivingEntityRenderLayerRegistrationCallback.EVENT.register((type, renderer, registrationHelper, context) -> {
            if(renderer instanceof AvatarRenderer<?> avatarRenderer) {
                registrationHelper.register(new TailRenderLayer(avatarRenderer, context.getModelSet()));
            }
        });
    }
}
