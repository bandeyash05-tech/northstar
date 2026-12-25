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
import net.minecraft.particle.ParticleTypes;

public class WandItem extends Item {
    public WandItem(Settings settings) {
        super(settings);
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);
        if (world instanceof ServerWorld server && user instanceof ServerPlayerEntity player) {
            var look = player.getRotationVector();
            for (int i = 1; i < 30; i++) {
                var p = player.getEyePos().add(look.multiply(i * 0.5));
                server.spawnParticles(ParticleTypes.END_ROD, p.x, p.y, p.z, 1, 0.05, 0.05, 0.05, 0);
                server.spawnParticles(ParticleTypes.SNOWFLAKE, p.x, p.y, p.z, 3, 0.3, 0.3, 0.3, 0.01);
            }
            world.playSound(null, player.getBlockPos(), ModContent.MAGIC, SoundCategory.PLAYERS, 1f, 1.2f);
            player.getItemCooldownManager().set(this, 20);
        }
        return TypedActionResult.success(stack, world.isClient());
    }
}
