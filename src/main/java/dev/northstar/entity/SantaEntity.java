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

public class SantaEntity extends FriendlyEntity {
    public SantaEntity(EntityType<? extends PathAwareEntity> type, World world) {
        super(type, world);
    }

    @Override
    protected ActionResult interactMob(PlayerEntity player, Hand hand) {
        if (hand != Hand.MAIN_HAND) return ActionResult.PASS;
        if (!getWorld().isClient()) {
            ItemStack held = player.getStackInHand(hand);
            if (held.isOf(ModContent.SNOWFLAKE_CRYSTAL) && held.getCount() >= 5) {
                held.decrementUnlessCreative(5, player);
                player.getInventory().offerOrDrop(new ItemStack(ModContent.GIFT_BOX, 3));
                player.getInventory().offerOrDrop(new ItemStack(ModContent.COMPASS));
                say(player, "Santa: Ho ho ho! Wonderful crystals. These presents are for you!");
                getWorld().playSound(null, getBlockPos(), ModContent.BELLS, SoundCategory.NEUTRAL, 1f, 1f);
            } else {
                say(player, "Santa: Merry Christmas! Bring me 5 Snowflake Crystals in one hand.");
            }
        }
        return ActionResult.success(getWorld().isClient());
    }
}
