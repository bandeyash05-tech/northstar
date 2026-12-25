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

import net.minecraft.item.Items;

public class ElfEntity extends FriendlyEntity {
    public ElfEntity(EntityType<? extends PathAwareEntity> type, World world) {
        super(type, world);
    }

    @Override
    protected ActionResult interactMob(PlayerEntity player, Hand hand) {
        if (hand != Hand.MAIN_HAND) return ActionResult.PASS;
        if (!getWorld().isClient()) {
            ItemStack held = player.getStackInHand(hand);
            if (held.isOf(Items.EMERALD)) {
                held.decrementUnlessCreative(1, player);
                player.getInventory().offerOrDrop(new ItemStack(ModContent.SNOWFLAKE_CRYSTAL, 2));
                say(player, "Elf: Two crystals, fresh from the workshop!");
            } else {
                say(player, "Elf: I trade 2 Snowflake Crystals for 1 emerald.");
            }
        }
        return ActionResult.success(getWorld().isClient());
    }
}
