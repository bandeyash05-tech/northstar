package dev.northstar.entity;

import dev.northstar.ModContent;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.sound.SoundCategory;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.world.World;

import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.util.math.Vec3d;

/** Rideable flying sleigh. Hold forward to fly where you look. */
public class SleighEntity extends FriendlyEntity {
    public SleighEntity(EntityType<? extends PathAwareEntity> type, World world) {
        super(type, world);
    }

    @Override
    protected void initGoals() {
    }

    @Override
    protected ActionResult interactMob(PlayerEntity player, Hand hand) {
        if (player.shouldCancelInteraction() || getPassengerList().size() >= 2) return ActionResult.PASS;
        if (!getWorld().isClient()) player.startRiding(this);
        return ActionResult.success(getWorld().isClient());
    }

    @Override
    protected boolean canAddPassenger(Entity passenger) {
        return getPassengerList().size() < 2;
    }

    @Override
    public LivingEntity getControllingPassenger() {
        return getFirstPassenger() instanceof PlayerEntity player ? player : null;
    }

    @Override
    protected void tickControlled(PlayerEntity player, Vec3d input) {
        super.tickControlled(player, input);
        setRotation(player.getYaw(), player.getPitch() * 0.4f);
        prevYaw = bodyYaw = headYaw = getYaw();
    }

    @Override
    public void travel(Vec3d input) {
        LivingEntity rider = getControllingPassenger();
        if (rider == null) {
            super.travel(input);
            return;
        }
        if (isLogicalSideForUpdatingMovement()) {
            Vec3d target = rider.forwardSpeed > 0 ? rider.getRotationVector().multiply(0.9) : Vec3d.ZERO;
            setVelocity(getVelocity().lerp(target, 0.08));
            move(net.minecraft.entity.MovementType.SELF, getVelocity());
        }
        updateLimbs(false);
    }

    @Override
    public void tick() {
        super.tick();
        if (getWorld().isClient() && hasPassengers() && getVelocity().lengthSquared() > 0.02) {
            for (int i = 0; i < 3; i++) {
                getWorld().addParticle(i == 0 ? ParticleTypes.END_ROD : ParticleTypes.SNOWFLAKE,
                        getParticleX(0.6), getY() + 0.2, getParticleZ(0.6), 0, -0.02, 0);
            }
        }
        if (!getWorld().isClient() && hasPassengers() && age % 40 == 0) {
            getWorld().playSound(null, getBlockPos(), ModContent.BELLS, SoundCategory.NEUTRAL, 0.6f, 1f);
        }
    }

    @Override
    public boolean handleFallDamage(float fallDistance, float multiplier, DamageSource source) {
        return false;
    }

    @Override
    public boolean isPushable() {
        return false;
    }
}
