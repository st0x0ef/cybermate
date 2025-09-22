package com.st0x0ef.cybermate;

import com.mojang.logging.LogUtils;
import com.st0x0ef.cybermate.common.registries.CreativeTabsRegistry;
import com.st0x0ef.cybermate.common.registries.EntitiesRegistry;
import com.st0x0ef.cybermate.common.registries.ItemsRegistry;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import org.slf4j.Logger;

@Mod(CyberMate.MODID)
public class CyberMate {
    public static final String MODID = "cybermate";
    public static final Logger LOGGER = LogUtils.getLogger();

    public CyberMate(IEventBus bus, ModContainer modContainer) {
        ItemsRegistry.ITEMS.register(bus);
        CreativeTabsRegistry.CREATIVE_MODE_TABS.register(bus);
        EntitiesRegistry.ENTITY_TYPE.register(bus);
        EntitiesRegistry.registerSpawnPlacements();

        bus.addListener(CyberMate::onAttributes);
    }

    public static void onAttributes(EntityAttributeCreationEvent event) {
        EntitiesRegistry.registerAttributes((entityType, attribute) -> event.put(entityType.get(), attribute.get().build()));
    }
}
