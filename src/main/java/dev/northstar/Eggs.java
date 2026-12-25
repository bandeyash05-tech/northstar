package dev.northstar;

public final class Eggs {
    public static void add(String name, net.minecraft.entity.EntityType<? extends net.minecraft.entity.mob.MobEntity> type, int a, int b) {
        ModContent.spawnEgg(name, type, a, b);
    }
}
