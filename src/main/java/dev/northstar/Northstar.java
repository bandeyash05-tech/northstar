package dev.northstar;

import dev.northstar.entity.ModEntities;
import dev.northstar.world.ModWorld;
import net.fabricmc.api.ModInitializer;
import net.minecraft.util.Identifier;

public final class Northstar implements ModInitializer {
    public static final String MOD_ID = "northstar";

    public static Identifier id(String path) {
        return Identifier.of(MOD_ID, path);
    }

    @Override
    public void onInitialize() {
        ModContent.WAND.getClass();
        ModEntities.register();
        ModContent.registerGroup();
        ModWorld.register();
        if (System.getenv("NORTHSTAR_SELFTEST") != null) SelfTest.register();
    }
}
