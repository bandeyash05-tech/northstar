package dev.northstar.world;

import dev.northstar.ModContent;
import dev.northstar.Northstar;
import dev.northstar.entity.ModEntities;
import net.minecraft.block.Blocks;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.inventory.LootableInventory;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.gen.feature.DefaultFeatureConfig;
import net.minecraft.world.gen.feature.Feature;
import net.minecraft.world.gen.feature.util.FeatureContext;

public class ChristmasTreeFeature extends Feature<DefaultFeatureConfig> {
    public ChristmasTreeFeature() {
        super(DefaultFeatureConfig.CODEC);
    }

    @Override
    public boolean generate(FeatureContext<DefaultFeatureConfig> context) {
        var world = context.getWorld();
        BlockPos base = context.getOrigin();
        if (!world.getBlockState(base.down()).isOpaque()) return false;
        int height = 9 + context.getRandom().nextInt(4);
        for (int y = 2; y < height; y++) {
            int r = Math.min(4, (height - y + 1) / 2);
            if (y % 2 == 1) r = Math.max(1, r - 1);
            for (int x = -r; x <= r; x++) {
                for (int z = -r; z <= r; z++) {
                    if (x * x + z * z > r * r + 1) continue;
                    BlockPos pos = base.add(x, y, z);
                    if (world.isAir(pos)) setBlockState(world, pos, ModContent.CHRISTMAS_LEAVES.getDefaultState());
                }
            }
        }
        for (int y = 0; y < height; y++) setBlockState(world, base.up(y), Blocks.SPRUCE_LOG.getDefaultState());
        setBlockState(world, base.up(height), ModContent.TREE_STAR.getDefaultState());
        setBlockState(world, base.add(1, 0, 0), ModContent.RED_PRESENT.getDefaultState());
        setBlockState(world, base.add(0, 0, -1), ModContent.BLUE_PRESENT.getDefaultState());
        return true;
    }
}
