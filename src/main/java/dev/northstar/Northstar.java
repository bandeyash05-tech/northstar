package dev.northstar;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public final class Northstar implements ModInitializer {
    public static final String MOD_ID = "northstar";

    public static Identifier id(String path) {
        return Identifier.of(MOD_ID, path);
    }

    @Override
    public void onInitialize() {
        Item crystal = Registry.register(Registries.ITEM, id("snowflake_crystal"), new Item(new Item.Settings()));
        Registry.register(Registries.ITEM_GROUP, id("christmas"), FabricItemGroup.builder()
                .displayName(Text.translatable("itemGroup.northstar.christmas"))
                .icon(() -> new ItemStack(crystal))
                .entries((context, entries) -> entries.add(crystal))
                .build());
    }
}
