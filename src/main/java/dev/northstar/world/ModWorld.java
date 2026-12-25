package dev.northstar.world;

import dev.northstar.Northstar;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.world.biome.BiomeKeys;
import net.minecraft.world.gen.GenerationStep;
import net.minecraft.world.gen.feature.DefaultFeatureConfig;
import net.minecraft.world.gen.feature.Feature;

public final class ModWorld {
    public static final Feature<DefaultFeatureConfig> TREE = feature("christmas_tree", new ChristmasTreeFeature());
    public static final Feature<DefaultFeatureConfig> CABIN = feature("cabin", new CabinFeature());

    private static Feature<DefaultFeatureConfig> feature(String name, Feature<DefaultFeatureConfig> feature) {
        return Registry.register(Registries.FEATURE, Northstar.id(name), feature);
    }

    public static void register() {
        for (String name : new String[] {"christmas_tree", "cabin"}) {
            BiomeModifications.addFeature(
                    BiomeSelectors.includeByKey(BiomeKeys.SNOWY_PLAINS, BiomeKeys.SNOWY_TAIGA),
                    GenerationStep.Feature.TOP_LAYER_MODIFICATION,
                    RegistryKey.of(RegistryKeys.PLACED_FEATURE, Northstar.id(name)));
        }
    }
}
