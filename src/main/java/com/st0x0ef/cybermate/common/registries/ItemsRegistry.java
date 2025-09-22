package com.st0x0ef.cybermate.common.registries;

import com.st0x0ef.cybermate.CyberMate;
import com.st0x0ef.cybermate.common.items.CyberMateItem;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ItemsRegistry {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(CyberMate.MODID);

    // Tools
    public static final DeferredItem<Item> CYBERMATE = ITEMS.registerItem("cybermate", CyberMateItem::new, new Item.Properties().stacksTo(1));

}