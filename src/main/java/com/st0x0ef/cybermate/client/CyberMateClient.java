package com.st0x0ef.cybermate.client;

import com.st0x0ef.cybermate.CyberMate;
import com.st0x0ef.cybermate.client.entities.model.CyberMateModel;
import com.st0x0ef.cybermate.client.entities.renderer.CyberMateRenderer;
import com.st0x0ef.cybermate.common.registries.EntitiesRegistry;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@Mod(value = CyberMate.MODID, dist = Dist.CLIENT)
@EventBusSubscriber(modid = CyberMate.MODID, value = Dist.CLIENT)
public class CyberMateClient {
    public CyberMateClient(ModContainer container) {

    }

    @SubscribeEvent
    public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(EntitiesRegistry.CYBER_MATE.get(), CyberMateRenderer::new);
    }

    @SubscribeEvent
    public static void registerEntityLayer(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(CyberMateModel.LAYER_LOCATION, CyberMateModel::createBodyLayer);
    }

}
