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

public class AdventItem extends Item {
    public AdventItem(Settings settings) {
        super(settings);
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);
        if (world instanceof ServerWorld server && user instanceof ServerPlayerEntity player) {
            long today = server.getServer().getOverworld().getTimeOfDay() / 24000L;
            AdventProgress.Data data = AdventProgress.get(player);
            if (data.door() >= 24) {
                player.sendMessage(Text.literal("All 24 doors are open. Merry Christmas!"), true);
            } else if (data.lastDay() == today) {
                player.sendMessage(Text.literal("Come back tomorrow (in-game) for the next door."), true);
            } else {
                int door = data.door() + 1;
                AdventProgress.set(player, new AdventProgress.Data(door, today));
                ItemStack reward = new ItemStack(door == 24 ? ModContent.WAND
                        : door % 4 == 0 ? ModContent.GIFT_BOX
                        : door % 2 == 0 ? ModContent.GINGERBREAD_MAN : ModContent.CANDY_CANE);
                player.getInventory().offerOrDrop(reward);
                player.sendMessage(Text.literal("Door " + door + " of 24 opened!"), true);
                world.playSound(null, player.getBlockPos(), ModContent.BELLS, SoundCategory.PLAYERS, 1f, 1f);
            }
        }
        return TypedActionResult.success(stack, world.isClient());
    }
}
