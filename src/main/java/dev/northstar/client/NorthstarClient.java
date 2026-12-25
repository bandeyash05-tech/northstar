package dev.northstar.client;

import com.mojang.brigadier.arguments.StringArgumentType;
import dev.northstar.entity.ModEntities;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.text.Text;
import static net.fabricmc.fabric.api.client.command.v2.ClientCommandManager.argument;
import static net.fabricmc.fabric.api.client.command.v2.ClientCommandManager.literal;

public final class NorthstarClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        Settings.load();
        EntityModelLayerRegistry.registerModelLayer(ReindeerModel.LAYER, ReindeerModel::data);
        EntityModelLayerRegistry.registerModelLayer(SleighModel.LAYER, SleighModel::data);
        EntityRendererRegistry.register(ModEntities.SANTA, c -> new PersonRenderer<>(c, "santa", 1.0f));
        EntityRendererRegistry.register(ModEntities.ELF, c -> new PersonRenderer<>(c, "elf", 0.65f));
        EntityRendererRegistry.register(ModEntities.REINDEER, ReindeerRenderer::new);
        EntityRendererRegistry.register(ModEntities.SLEIGH, SleighRenderer::new);

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            var world = client.world;
            var player = client.player;
            if (world == null || player == null || client.isPaused()) return;
            if (!world.isSkyVisible(player.getBlockPos().up())) return;
            var random = world.getRandom();
            for (int i = 0; i < Settings.preset.snow; i++) {
                world.addParticle(ParticleTypes.SNOWFLAKE,
                        player.getX() + random.nextDouble() * 24 - 12,
                        player.getY() + 4 + random.nextDouble() * 6,
                        player.getZ() + random.nextDouble() * 24 - 12,
                        0, -0.08, 0);
            }
        });

        ScreenEvents.AFTER_INIT.register((client, screen, width, height) -> {
            if (!(screen instanceof TitleScreen) || !Settings.preset.titleEffects) return;
            ScreenEvents.afterRender(screen).register((s, context, mouseX, mouseY, delta) -> {
                long time = System.currentTimeMillis();
                for (int i = 0; i < 80; i++) {
                    int x = (int) ((i * 97 + Math.sin(time / 900.0 + i) * 8 + s.width) % s.width);
                    int y = (int) ((i * 53 + time / (20 + i % 5 * 8)) % s.height);
                    context.fill(x, y, x + 2, y + 2, 0xB0FFFFFF);
                }
                context.drawCenteredTextWithShadow(client.textRenderer,
                        Text.literal("NORTHSTAR  -  LET THE MAGIC BEGIN"), s.width / 2, 8, 0xFFF0C33C);
            });
        });

        ClientCommandRegistrationCallback.EVENT.register((dispatcher, access) -> dispatcher.register(
                literal("northstar").then(argument("preset", StringArgumentType.word())
                        .suggests((context, builder) -> {
                            for (var p : Settings.Preset.values()) builder.suggest(p.name().toLowerCase(java.util.Locale.ROOT));
                            return builder.buildFuture();
                        })
                        .executes(context -> {
                            boolean ok = Settings.set(StringArgumentType.getString(context, "preset"));
                            context.getSource().sendFeedback(Text.literal(ok
                                    ? "NORTHSTAR preset: " + Settings.preset
                                    : "Use potato, low, medium, high, ultra or cinematic."));
                            return ok ? 1 : 0;
                        }))));
    }
}
