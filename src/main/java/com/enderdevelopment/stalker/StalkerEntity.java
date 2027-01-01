package com.enderdevelopment.stalker;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

import java.util.EnumSet;

public final class StalkerEntity extends Mob {
    private static final int STALKER_STATE = 0;
    private static final int KNOCKER_STATE = 1;
    private static final int UNMASKED_STATE = 2;
    private int state;
    private int stateTicks;
    private int knockCooldown;

    public StalkerEntity(EntityType<? extends Mob> type, Level level) {
        super(type, level);
        this.state = STALKER_STATE;
        this.setNoAi(false);
    }

    @Override
    protected void registerGoals() {
        this.getGoalSelector().addGoal(1, new StalkerChaseGoal(this));
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide()) return;
        stateTicks++;
        if (state == STALKER_STATE && stateTicks > 20 * 45) transform(KNOCKER_STATE);
        if (state == KNOCKER_STATE && stateTicks > 20 * 35) transform(UNMASKED_STATE);
        if (knockCooldown > 0) knockCooldown--;
        if (state == KNOCKER_STATE && horizontalDistanceToNearestPlayer() < 5.0 && knockCooldown == 0) {
            playSound(SoundEvents.WOODEN_DOOR_OPEN, 1.2f, 0.65f);
            knockCooldown = 80;
        }
    }

    private double horizontalDistanceToNearestPlayer() {
        Player player = level().getNearestPlayer(this, 64);
        return player == null ? 999.0 : distanceTo(player);
    }

    private void transform(int nextState) {
        state = nextState;
        stateTicks = 0;
        refreshDimensions();
        playSound(nextState == KNOCKER_STATE ? SoundEvents.WOODEN_TRAPDOOR_CLOSE : SoundEvents.ENDERMAN_STARE,
                1.0f, nextState == UNMASKED_STATE ? 0.45f : 0.8f);
    }

    public int getStalkerState() {
        return state;
    }

    @Override
    public EntityDimensions getDefaultDimensions(net.minecraft.world.entity.Pose pose) {
        return switch (state) {
            case KNOCKER_STATE -> EntityDimensions.scalable(0.8f, 2.8f);
            case UNMASKED_STATE -> EntityDimensions.scalable(1.0f, 3.4f);
            default -> EntityDimensions.scalable(0.7f, 2.2f);
        };
    }

    @Override protected SoundEvent getAmbientSound() {
        return state == STALKER_STATE ? SoundEvents.ALLAY_AMBIENT_WITHOUT_ITEM :
                state == KNOCKER_STATE ? SoundEvents.WOODEN_DOOR_CLOSE : SoundEvents.ENDERMAN_AMBIENT;
    }

    private static final class StalkerChaseGoal extends Goal {
        private final StalkerEntity stalker;
        private Player target;
        StalkerChaseGoal(StalkerEntity stalker) {
            this.stalker = stalker;
            setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
        }
        @Override public boolean canUse() {
            target = stalker.level().getNearestPlayer(stalker, 96);
            return target != null && !target.isSpectator();
        }
        @Override public boolean canContinueToUse() {
            return target != null && target.isAlive() && stalker.distanceTo(target) < 120;
        }
        @Override public void tick() {
            stalker.getLookControl().setLookAt(target);
            double distance = stalker.distanceTo(target);
            double speed = stalker.state == STALKER_STATE ? 0.55 : stalker.state == KNOCKER_STATE ? 0.8 : 1.15;
            if (distance > (stalker.state == KNOCKER_STATE ? 4.0 : 2.5)) stalker.getNavigation().moveTo(target, speed);
            else if (stalker.state == UNMASKED_STATE) stalker.getNavigation().stop();
        }
    }
}
