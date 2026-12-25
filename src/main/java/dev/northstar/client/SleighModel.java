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

final class SleighModel extends SinglePartEntityModel<SleighEntity> {
    static final EntityModelLayer LAYER = new EntityModelLayer(Northstar.id("sleigh"), "main");
    private final ModelPart root;

    SleighModel(ModelPart root) {
        this.root = root;
    }

    static TexturedModelData data() {
        ModelData model = new ModelData();
        ModelPartData root = model.getRoot();
        root.addChild("floor", ModelPartBuilder.create().uv(0, 0).cuboid(-8f, 0f, -12f, 16f, 2f, 24f), ModelTransform.pivot(0f, 18f, 0f));
        root.addChild("left", ModelPartBuilder.create().uv(0, 26).cuboid(7f, -8f, -6f, 1f, 8f, 18f), ModelTransform.pivot(0f, 18f, 0f));
        root.addChild("right", ModelPartBuilder.create().uv(0, 26).cuboid(-8f, -8f, -6f, 1f, 8f, 18f), ModelTransform.pivot(0f, 18f, 0f));
        root.addChild("front", ModelPartBuilder.create().uv(0, 52).cuboid(-8f, -9f, -13f, 16f, 9f, 2f), ModelTransform.pivot(0f, 18f, 0f));
        root.addChild("back", ModelPartBuilder.create().uv(0, 52).cuboid(-8f, -11f, 11f, 16f, 11f, 1f), ModelTransform.pivot(0f, 18f, 0f));
        root.addChild("runner_l", ModelPartBuilder.create().uv(0, 26).cuboid(6f, 4f, -14f, 2f, 2f, 28f), ModelTransform.pivot(0f, 18f, 0f));
        root.addChild("runner_r", ModelPartBuilder.create().uv(0, 26).cuboid(-8f, 4f, -14f, 2f, 2f, 28f), ModelTransform.pivot(0f, 18f, 0f));
        return TexturedModelData.of(model, 64, 64);
    }

    @Override
    public ModelPart getPart() {
        return root;
    }

    @Override
    public void setAngles(SleighEntity entity, float limbAngle, float limbDistance, float age, float headYaw, float headPitch) {
    }
}
