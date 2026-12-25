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

import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;

public class ReindeerEntity extends FriendlyEntity {
    public ReindeerEntity(EntityType<? extends PathAwareEntity> type, World world) {
        super(type, world);
    }

    @Override
    protected void initGoals() {
        super.initGoals();
        goalSelector.add(3, new TemptGoal(this, 1.0, stack -> stack.isOf(ModContent.REINDEER_TREAT), false));
    }

    @Override
    protected ActionResult interactMob(PlayerEntity player, Hand hand) {
        ItemStack held = player.getStackInHand(hand);
        if (!held.isOf(ModContent.REINDEER_TREAT)) return ActionResult.PASS;
        if (getWorld() instanceof ServerWorld server) {
            held.decrementUnlessCreative(1, player);
            heal(10);
            server.spawnParticles(ParticleTypes.HEART, getX(), getY() + 1.8, getZ(), 5, 0.4, 0.3, 0.4, 0);
        }
        return ActionResult.success(getWorld().isClient());
    }
}
