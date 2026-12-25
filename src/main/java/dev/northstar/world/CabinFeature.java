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

public class CabinFeature extends Feature<DefaultFeatureConfig> {
    public CabinFeature() {
        super(DefaultFeatureConfig.CODEC);
    }

    @Override
    public boolean generate(FeatureContext<DefaultFeatureConfig> context) {
        var world = context.getWorld();
        BlockPos base = context.getOrigin();
        // only build on roughly level, solid ground
        for (int x = -3; x <= 3; x += 3) {
            for (int z = -3; z <= 3; z += 3) {
                if (!world.getBlockState(base.add(x, -1, z)).isOpaque()) return false;
            }
        }
        for (int x = -3; x <= 3; x++) {
            for (int z = -3; z <= 3; z++) {
                boolean wall = Math.abs(x) == 3 || Math.abs(z) == 3;
                boolean corner = Math.abs(x) == 3 && Math.abs(z) == 3;
                setBlockState(world, base.add(x, -1, z), Blocks.SPRUCE_PLANKS.getDefaultState());
                for (int y = 0; y < 4; y++) {
                    var state = corner ? ModContent.CANDY_CANE_BLOCK.getDefaultState()
                            : wall ? ModContent.GINGERBREAD_BLOCK.getDefaultState() : Blocks.AIR.getDefaultState();
                    setBlockState(world, base.add(x, y, z), state);
                }
                setBlockState(world, base.add(x, 4, z), wall
                        ? ModContent.FAIRY_LIGHTS.getDefaultState() : Blocks.SPRUCE_PLANKS.getDefaultState());
            }
        }
        setBlockState(world, base.add(0, 0, 3), Blocks.AIR.getDefaultState());
        setBlockState(world, base.add(0, 1, 3), Blocks.AIR.getDefaultState());
        setBlockState(world, base.add(0, 3, 0), ModContent.CHRISTMAS_LANTERN.getDefaultState()
                .with(net.minecraft.block.LanternBlock.HANGING, true));
        BlockPos chest = base.add(-2, 0, -2);
        setBlockState(world, chest, Blocks.CHEST.getDefaultState());
        LootableInventory.setLootTable(world, context.getRandom(), chest,
                RegistryKey.of(RegistryKeys.LOOT_TABLE, Northstar.id("chests/cabin")));
        MobEntity resident = (context.getRandom().nextInt(4) == 0 ? ModEntities.SANTA : ModEntities.ELF)
                .create(world.toServerWorld());
        if (resident != null) {
            resident.refreshPositionAndAngles(base.getX() + 0.5, base.getY(), base.getZ() + 0.5, 0, 0);
            resident.initialize(world, world.getLocalDifficulty(base), SpawnReason.STRUCTURE, null);
            resident.setPersistent();
            world.spawnEntity(resident);
        }
        return true;
    }
}
