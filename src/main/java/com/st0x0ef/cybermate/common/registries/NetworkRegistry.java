package com.st0x0ef.cybermate.common.registries;

import com.st0x0ef.cybermate.CyberMate;
import com.st0x0ef.cybermate.common.network.SyncCyberMateData;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

@EventBusSubscriber(modid = CyberMate.MODID)
public class NetworkRegistry {
    @SubscribeEvent
    public static void register(RegisterPayloadHandlersEvent event) {
        final PayloadRegistrar registrar = event.registrar("1");
        registrar.playToClient(
                SyncCyberMateData.TYPE,
                SyncCyberMateData.STREAM_CODEC,
                SyncCyberMateData::handle
        );
    }
}