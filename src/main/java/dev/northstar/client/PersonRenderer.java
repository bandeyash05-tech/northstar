package dev.northstar.client;

import dev.northstar.Northstar;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.model.*;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;

import net.minecraft.client.render.entity.BipedEntityRenderer;
import net.minecraft.entity.mob.MobEntity;

final class PersonRenderer<T extends MobEntity> extends BipedEntityRenderer<T, BipedEntityModel<T>> {
    private final Identifier texture;
    private final float size;

    PersonRenderer(EntityRendererFactory.Context context, String name, float size) {
        super(context, new BipedEntityModel<>(context.getPart(EntityModelLayers.PLAYER)), 0.5f * size);
        this.texture = Northstar.id("textures/entity/" + name + ".png");
        this.size = size;
    }

    @Override
    protected void scale(T entity, MatrixStack matrices, float amount) {
        matrices.scale(size, size, size);
    }

    @Override
    public Identifier getTexture(T entity) {
        return texture;
    }
}
