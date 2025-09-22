package com.st0x0ef.cybermate.client.entities.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.st0x0ef.cybermate.CyberMate;
import com.st0x0ef.cybermate.common.entities.CyberMateEntity;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

public class CyberMateModel<T extends CyberMateEntity> extends EntityModel<T> {
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(CyberMate.MODID, "entity/cybermate"), "main");

    private final ModelPart head;
    private final ModelPart bb_main;

    public CyberMateModel(ModelPart root) {
        this.head = root.getChild("head");
        this.bb_main = root.getChild("bb_main");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition head = partdefinition.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -6.0F, -2.0F, 8.0F, 6.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(16, 21).addBox(4.0F, -4.0F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(16, 21).addBox(-5.0F, -4.0F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(16, 18).addBox(-1.0F, -7.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 14.0F, 0.0F));

        PartDefinition bb_main = partdefinition.addOrReplaceChild("bb_main", CubeListBuilder.create().texOffs(0, 10).addBox(2.0F, -2.0F, -3.0F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(16, 10).addBox(-4.0F, -2.0F, -3.0F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(0, 18).addBox(-3.0F, -10.0F, -1.0F, 6.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 0.0F));

        return LayerDefinition.create(meshdefinition, 32, 32);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.head.yRot = 0.0F;
        this.head.xRot = 0.0F;

        var owner = entity.getOwner();
        if (owner == null) return;

        double dx = owner.getX() - entity.getX();
        double dz = owner.getZ() - entity.getZ();
        double dy = owner.getEyeY() - entity.getEyeY();

        double horizSq = dx * dx + dz * dz;
        if (horizSq < 1.0e-6) return;

        float yawToOwnerDeg = (float) (Math.atan2(dz, dx) * Mth.RAD_TO_DEG) - 90.0F;

        float bodyYawDeg = entity.yBodyRot;
        float relYawRad = Mth.wrapDegrees(yawToOwnerDeg - bodyYawDeg) * Mth.DEG_TO_RAD;

        float horiz = (float) Math.sqrt(horizSq);
        float pitchToOwner = (float) -Math.atan2(dy, horiz);

        float maxYaw = 60.0F * Mth.DEG_TO_RAD;
        float maxPitch = 45.0F * Mth.DEG_TO_RAD;

        this.head.yRot = Mth.clamp(relYawRad, -maxYaw, maxYaw);
        this.head.xRot = Mth.clamp(pitchToOwner, -maxPitch, maxPitch);
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int i, int i1, int i2) {
        poseStack.scale(1.25f, 1.25f, 1.25f);

        head.render(poseStack, vertexConsumer, i, i1, i2);
        bb_main.render(poseStack, vertexConsumer, i, i1, i2);
    }
}