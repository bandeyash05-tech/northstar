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
import net.minecraft.loot.context.LootContextParameterSet;
import net.minecraft.loot.context.LootContextTypes;
import net.minecraft.loot.context.LootContextParameters;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;

public class GiftItem extends Item {
    public GiftItem(Settings settings) {
        super(settings);
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);
        if (world instanceof ServerWorld server && user instanceof ServerPlayerEntity player) {
            var table = server.getServer().getReloadableRegistries()
                    .getLootTable(RegistryKey.of(RegistryKeys.LOOT_TABLE, Northstar.id("gameplay/gift")));
            var params = new LootContextParameterSet.Builder(server)
                    .add(LootContextParameters.ORIGIN, player.getPos())
                    .build(LootContextTypes.CHEST);
            table.generateLoot(params).forEach(loot -> player.getInventory().offerOrDrop(loot));
            world.playSound(null, player.getBlockPos(), ModContent.MAGIC, SoundCategory.PLAYERS, 1f, 1f);
            stack.decrementUnlessCreative(1, player);
        }
        return TypedActionResult.success(stack, world.isClient());
    }
}
