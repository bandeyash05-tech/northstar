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

final class ReindeerModel extends SinglePartEntityModel<ReindeerEntity> {
    static final EntityModelLayer LAYER = new EntityModelLayer(Northstar.id("reindeer"), "main");
    private final ModelPart root;

    ReindeerModel(ModelPart root) {
        this.root = root;
    }

    static TexturedModelData data() {
        ModelData model = new ModelData();
        ModelPartData root = model.getRoot();
        root.addChild("body", ModelPartBuilder.create().uv(0, 0).cuboid(-5f, -4f, -8f, 10f, 8f, 16f), ModelTransform.pivot(0f, 11f, 0f));
        ModelPartData head = root.addChild("head", ModelPartBuilder.create().uv(0, 48).cuboid(-3f, -5f, -7f, 6f, 6f, 8f), ModelTransform.pivot(0f, 8f, -8f));
        head.addChild("antler_l", ModelPartBuilder.create().uv(48, 32).cuboid(2f, -10f, -2f, 1f, 6f, 1f), ModelTransform.pivot(0f, 0f, 0f));
        head.addChild("antler_r", ModelPartBuilder.create().uv(48, 32).cuboid(-3f, -10f, -2f, 1f, 6f, 1f), ModelTransform.pivot(0f, 0f, 0f));
        head.addChild("tine_l", ModelPartBuilder.create().uv(48, 40).cuboid(3f, -9f, -2f, 3f, 1f, 1f), ModelTransform.pivot(0f, 0f, 0f));
        head.addChild("tine_r", ModelPartBuilder.create().uv(48, 40).cuboid(-6f, -9f, -2f, 3f, 1f, 1f), ModelTransform.pivot(0f, 0f, 0f));
        root.addChild("leg0", ModelPartBuilder.create().uv(0, 32).cuboid(-1.5f, 0f, -1.5f, 3f, 10f, 3f), ModelTransform.pivot(-3f, 14f, -6f));
        root.addChild("leg1", ModelPartBuilder.create().uv(0, 32).cuboid(-1.5f, 0f, -1.5f, 3f, 10f, 3f), ModelTransform.pivot(3f, 14f, -6f));
        root.addChild("leg2", ModelPartBuilder.create().uv(0, 32).cuboid(-1.5f, 0f, -1.5f, 3f, 10f, 3f), ModelTransform.pivot(-3f, 14f, 6f));
        root.addChild("leg3", ModelPartBuilder.create().uv(0, 32).cuboid(-1.5f, 0f, -1.5f, 3f, 10f, 3f), ModelTransform.pivot(3f, 14f, 6f));
        return TexturedModelData.of(model, 64, 64);
    }

    @Override
    public ModelPart getPart() {
        return root;
    }

    @Override
    public void setAngles(ReindeerEntity entity, float limbAngle, float limbDistance, float age, float headYaw, float headPitch) {
        ModelPart head = root.getChild("head");
        head.yaw = headYaw * 0.017453292f;
        head.pitch = headPitch * 0.017453292f;
        for (int i = 0; i < 4; i++) {
            float phase = (i == 0 || i == 3) ? 0f : 3.14159f;
            root.getChild("leg" + i).pitch = (float) Math.cos(limbAngle * 0.66f + phase) * 1.2f * limbDistance;
        }
    }
}
