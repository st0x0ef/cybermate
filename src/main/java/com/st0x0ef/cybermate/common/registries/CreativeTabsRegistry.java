package com.st0x0ef.cybermate.common.registries;

import com.st0x0ef.cybermate.CyberMate;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class CreativeTabsRegistry {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, CyberMate.MODID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> CYBERMATE_TAB = CREATIVE_MODE_TABS.register("cybermate", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.cybermate"))
            .icon(() -> ItemsRegistry.CYBERMATE.get().getDefaultInstance())
            .displayItems((parameters, output) -> {
                output.accept(ItemsRegistry.CYBERMATE.get());
            }).build());
}
