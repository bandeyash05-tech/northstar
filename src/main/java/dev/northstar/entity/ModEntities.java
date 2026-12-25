package dev.northstar.entity;

import dev.northstar.ModContent;
import dev.northstar.Northstar;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.entity.SpawnLocationTypes;
import net.minecraft.entity.SpawnRestriction;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.world.Heightmap;
import net.minecraft.world.biome.BiomeKeys;

public final class ModEntities {
    public static final EntityType<SantaEntity> SANTA = type("santa",
            EntityType.Builder.create(SantaEntity::new, SpawnGroup.CREATURE).dimensions(0.7f, 1.95f));
    public static final EntityType<ElfEntity> ELF = type("elf",
            EntityType.Builder.create(ElfEntity::new, SpawnGroup.CREATURE).dimensions(0.5f, 1.2f));
    public static final EntityType<ReindeerEntity> REINDEER = type("reindeer",
            EntityType.Builder.create(ReindeerEntity::new, SpawnGroup.CREATURE).dimensions(0.9f, 1.5f));
    public static final EntityType<SleighEntity> SLEIGH = type("sleigh",
            EntityType.Builder.create(SleighEntity::new, SpawnGroup.MISC).dimensions(1.6f, 0.9f));

    private static <T extends MobEntity> EntityType<T> type(String name, EntityType.Builder<T> builder) {
        return Registry.register(Registries.ENTITY_TYPE, Northstar.id(name), builder.build(name));
    }

    public static void register() {
        FabricDefaultAttributeRegistry.register(SANTA, FriendlyEntity.attributes());
        FabricDefaultAttributeRegistry.register(ELF, FriendlyEntity.attributes());
        FabricDefaultAttributeRegistry.register(REINDEER, FriendlyEntity.attributes());
        FabricDefaultAttributeRegistry.register(SLEIGH, FriendlyEntity.attributes());
        ModContent.class.getName();
        egg("santa_spawn_egg", SANTA, 0xC01E2D, 0xFFFFFF);
        egg("elf_spawn_egg", ELF, 0x1E6E37, 0xF0C33C);
        egg("reindeer_spawn_egg", REINDEER, 0x965A2D, 0xD8C0A0);
        egg("sleigh_spawn_egg", SLEIGH, 0xA0141E, 0xF0C33C);
        BiomeModifications.addSpawn(
                BiomeSelectors.includeByKey(BiomeKeys.SNOWY_PLAINS, BiomeKeys.SNOWY_TAIGA),
                SpawnGroup.CREATURE, REINDEER, 8, 2, 4);
        SpawnRestriction.register(REINDEER, SpawnLocationTypes.ON_GROUND, Heightmap.Type.MOTION_BLOCKING_NO_LEAVES,
                (type, world, reason, pos, random) -> world.getBaseLightLevel(pos, 0) > 8);
    }

    private static void egg(String name, EntityType<? extends MobEntity> type, int a, int b) {
        dev.northstar.Eggs.add(name, type, a, b);
    }
}
