package dev.northstar;

import dev.northstar.entity.ModEntities;
import dev.northstar.world.ModWorld;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.gen.feature.DefaultFeatureConfig;
import net.minecraft.world.gen.feature.util.FeatureContext;
import java.util.Optional;

/** Runs on a dedicated server in CI when NORTHSTAR_SELFTEST is set. */
final class SelfTest {
    static void register() {
        ServerLifecycleEvents.SERVER_STARTED.register(server -> {
            try {
                var pole = server.getWorld(RegistryKey.of(RegistryKeys.WORLD, Northstar.id("north_pole")));
                check(pole != null, "north pole dimension loaded");
                pole.getChunk(0, 0);
                BlockPos pos = new BlockPos(0, 200, 0);
                for (int x = -3; x <= 3; x++) {
                    for (int z = -3; z <= 3; z++) {
                        pole.setBlockState(pos.add(x, -1, z), net.minecraft.block.Blocks.STONE.getDefaultState());
                    }
                }
                for (var feature : java.util.List.of(ModWorld.TREE, ModWorld.CABIN)) {
                    check(feature.generate(new FeatureContext<>(Optional.empty(), pole,
                            pole.getChunkManager().getChunkGenerator(), pole.getRandom(), pos,
                            DefaultFeatureConfig.INSTANCE)), "feature generated");
                }
                for (EntityType<?> type : java.util.List.of(ModEntities.SANTA, ModEntities.ELF,
                        ModEntities.REINDEER, ModEntities.SLEIGH)) {
                    check(type.spawn(pole, pos.up(8), SpawnReason.COMMAND) != null, "spawned " + type);
                }
                check(server.getRecipeManager().get(Northstar.id("north_star_compass")).isPresent(), "recipes loaded");
                System.out.println("NORTHSTAR_SELFTEST PASSED");
            } catch (Throwable t) {
                t.printStackTrace();
                System.out.println("NORTHSTAR_SELFTEST FAILED");
            }
            server.stop(false);
        });
    }

    private static void check(boolean ok, String what) {
        if (!ok) throw new IllegalStateException(what);
        System.out.println("selftest ok: " + what);
    }
}
