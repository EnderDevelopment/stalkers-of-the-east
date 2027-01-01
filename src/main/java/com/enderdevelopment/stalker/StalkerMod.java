package com.enderdevelopment.stalker;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public final class StalkerMod implements ModInitializer {
    public static final String MOD_ID = "stalker";
    public static final EntityType<StalkerEntity> STALKER = registerEntity();

    private static EntityType<StalkerEntity> registerEntity() {
        ResourceKey<EntityType<?>> key = ResourceKey.create(Registries.ENTITY_TYPE,
                Identifier.fromNamespaceAndPath(MOD_ID, "stalker"));
        return Registry.register(BuiltInRegistries.ENTITY_TYPE, key,
                EntityType.Builder.of(StalkerEntity::new, MobCategory.MONSTER)
                        .sized(0.7f, 2.2f).canSpawnFarFromPlayer().clientTrackingRange(64).build(key));
    }

    @Override
    public void onInitialize() {
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            if (server.getTickCount() % 1200 != 0) return;
            for (ServerPlayer player : server.getPlayerList().getPlayers()) {
                ServerLevel level = (ServerLevel) player.level();
                if (level.getEntitiesOfClass(StalkerEntity.class, player.getBoundingBox().inflate(192)).isEmpty()) {
                    StalkerEntity entity = STALKER.create(level, net.minecraft.world.entity.EntitySpawnReason.EVENT);
                    if (entity != null) {
                        double angle = level.getRandom().nextDouble() * Math.PI * 2.0;
                        entity.setPos(player.getX() + Math.cos(angle) * 48.0, player.getY(),
                                player.getZ() + Math.sin(angle) * 48.0);
                        level.addFreshEntity(entity);
                    }
                }
            }
        });
    }
}
