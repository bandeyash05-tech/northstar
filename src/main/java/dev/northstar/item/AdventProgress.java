package dev.northstar.item;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import dev.northstar.Northstar;
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.minecraft.server.network.ServerPlayerEntity;

@SuppressWarnings("UnstableApiUsage")
public final class AdventProgress {
    public record Data(int door, long lastDay) {
        static final Codec<Data> CODEC = RecordCodecBuilder.create(i -> i.group(
                Codec.INT.fieldOf("door").forGetter(Data::door),
                Codec.LONG.fieldOf("last_day").forGetter(Data::lastDay)).apply(i, Data::new));
    }

    private static final AttachmentType<Data> TYPE = AttachmentRegistry.<Data>builder()
            .persistent(Data.CODEC).copyOnDeath().buildAndRegister(Northstar.id("advent"));

    static Data get(ServerPlayerEntity player) {
        Data data = player.getAttached(TYPE);
        return data == null ? new Data(0, -1) : data;
    }

    static void set(ServerPlayerEntity player, Data data) {
        player.setAttached(TYPE, data);
    }
}
