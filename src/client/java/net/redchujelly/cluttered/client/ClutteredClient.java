package net.redchujelly.cluttered.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.object.boat.BoatModel;
import net.minecraft.client.renderer.entity.BoatRenderer;
import net.minecraft.resources.Identifier;
import net.redchujelly.cluttered.Cluttered;
import net.redchujelly.cluttered.setup.BoatRegistration;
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
        BoatRegistration.BOATS.forEach((wood, boats) -> {
            // The renderer reads textures/entity/<layer path>.png
            ModelLayerLocation boat = layer("boat/" + wood);
            ModelLayerLocation chestBoat = layer("chest_boat/" + wood);
            ModelLayerRegistry.registerModelLayer(boat, BoatModel::createBoatModel);
            ModelLayerRegistry.registerModelLayer(chestBoat, BoatModel::createChestBoatModel);
            EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, boats.boat().get(), context -> new BoatRenderer(context, boat));
            EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, boats.chestBoat().get(), context -> new BoatRenderer(context, chestBoat));
        });
    }

    private static ModelLayerLocation layer(String path) {
        return new ModelLayerLocation(Identifier.fromNamespaceAndPath(Cluttered.MODID, path), "main");
    }
}
