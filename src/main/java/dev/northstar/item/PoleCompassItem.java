package dev.northstar.item;

import dev.northstar.ModContent;
import dev.northstar.Northstar;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.world.Heightmap;

public class PoleCompassItem extends Item {
    public PoleCompassItem(Settings settings) {
        super(settings);
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);
        if (world instanceof ServerWorld server && user instanceof ServerPlayerEntity player) {
            var pole = RegistryKey.of(RegistryKeys.WORLD, Northstar.id("north_pole"));
            var target = server.getServer().getWorld(world.getRegistryKey().equals(pole) ? World.OVERWORLD : pole);
            if (target == null) {
                player.sendMessage(Text.literal("The North Pole is not available in this world."), true);
            } else {
                int x = player.getBlockX(), z = player.getBlockZ();
                target.getChunk(x >> 4, z >> 4);
                int y = target.getTopY(Heightmap.Type.MOTION_BLOCKING, x, z) + 1;
                player.teleport(target, x + 0.5, y, z + 0.5, player.getYaw(), player.getPitch());
                target.playSound(null, player.getBlockPos(), ModContent.MAGIC, SoundCategory.PLAYERS, 1f, 1f);
                player.getItemCooldownManager().set(this, 100);
            }
        }
        return TypedActionResult.success(stack, world.isClient());
    }
}
