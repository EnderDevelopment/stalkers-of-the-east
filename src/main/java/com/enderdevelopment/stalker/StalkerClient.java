package com.enderdevelopment.stalker;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.resources.Identifier;

public final class StalkerClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityRendererRegistry.register(StalkerMod.STALKER, StalkerRenderer::new);
    }

    private static final class StalkerRenderer extends EntityRenderer<StalkerEntity, EntityRenderState> {
        StalkerRenderer(EntityRendererProvider.Context context) {
            super(context);
            this.shadowRadius = 0.45f;
        }
        @Override public EntityRenderState createRenderState() {
            return new EntityRenderState();
        }
    }
}
