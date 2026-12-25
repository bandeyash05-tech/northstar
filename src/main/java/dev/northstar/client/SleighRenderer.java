package dev.northstar.client;

import dev.northstar.Northstar;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.model.*;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;

import dev.northstar.entity.SleighEntity;

final class SleighRenderer extends MobEntityRenderer<SleighEntity, SleighModel> {
    private static final Identifier TEXTURE = Northstar.id("textures/entity/sleigh.png");

    SleighRenderer(EntityRendererFactory.Context context) {
        super(context, new SleighModel(context.getPart(SleighModel.LAYER)), 0.7f);
    }

    @Override
    public Identifier getTexture(SleighEntity entity) {
        return TEXTURE;
    }
}
