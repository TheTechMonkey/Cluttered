package net.redchujelly.cluttered.client;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.core.WritableRegistry;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.client.renderer.blockentity.HangingSignRenderer;
import net.minecraft.client.renderer.blockentity.StandingSignRenderer;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.redchujelly.cluttered.setup.EntityTypeRegistration;
import net.redchujelly.cluttered.setup.TileEntityRegistration;

public class ClutteredClient implements ClientModInitializer {
    @SuppressWarnings("unchecked")
    private static final WritableRegistry<BlockEntityRendererProvider<?, ?>> BLOCK_ENTITY_RENDERERS =
            (WritableRegistry<BlockEntityRendererProvider<?, ?>>) BuiltInClientRegistries.BLOCK_ENTITY_RENDERER;

    @Override
    public void onInitializeClient() {
        EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, EntityTypeRegistration.CHAIR_ENTITY.get(), ChairEntityRenderer::new);
        BlockEntityRenderers.register(BLOCK_ENTITY_RENDERERS, TileEntityRegistration.CLUTTERED_SIGN_BE.get(), StandingSignRenderer::new);
        BlockEntityRenderers.register(BLOCK_ENTITY_RENDERERS, TileEntityRegistration.CLUTTERED_HANGING_SIGN_BE.get(), HangingSignRenderer::new);
    }
}
