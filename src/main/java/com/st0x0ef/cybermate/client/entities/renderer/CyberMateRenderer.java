package com.st0x0ef.cybermate.client.entities.renderer;

import com.st0x0ef.cybermate.CyberMate;
import com.st0x0ef.cybermate.client.entities.model.CyberMateModel;
import com.st0x0ef.cybermate.common.entities.CyberMateEntity;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class CyberMateRenderer extends MobRenderer<CyberMateEntity, EntityModel<CyberMateEntity>> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(CyberMate.MODID, "textures/entities/cybermate.png");

    public CyberMateRenderer(EntityRendererProvider.Context context) {
        super(context, new CyberMateModel<>(context.bakeLayer(CyberMateModel.LAYER_LOCATION)), 0.5f);
    }

    @Override
    public ResourceLocation getTextureLocation(CyberMateEntity cyberMateEntity) {
        return TEXTURE;
    }

    @Override
    public boolean shouldRender(CyberMateEntity livingEntity, Frustum camera, double camX, double camY, double camZ) {
        return camera.isVisible(livingEntity.getBoundingBoxForCulling());
    }
}
