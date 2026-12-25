package dev.northstar.client;

import dev.northstar.Northstar;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.model.*;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;

import dev.northstar.entity.ReindeerEntity;

final class ReindeerRenderer extends MobEntityRenderer<ReindeerEntity, ReindeerModel> {
    private static final Identifier TEXTURE = Northstar.id("textures/entity/reindeer.png");

    ReindeerRenderer(EntityRendererFactory.Context context) {
        super(context, new ReindeerModel(context.getPart(ReindeerModel.LAYER)), 0.7f);
    }

    @Override
    public Identifier getTexture(ReindeerEntity entity) {
        return TEXTURE;
    }
}
