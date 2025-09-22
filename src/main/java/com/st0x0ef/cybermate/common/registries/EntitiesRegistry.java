package com.st0x0ef.cybermate.common.registries;

import com.google.common.base.Suppliers;
import com.st0x0ef.cybermate.CyberMate;
import com.st0x0ef.cybermate.common.entities.CyberMateEntity;
import dev.architectury.registry.level.entity.SpawnPlacementsRegistry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.level.levelgen.Heightmap;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.BiConsumer;
import java.util.function.Supplier;

public class EntitiesRegistry {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPE = DeferredRegister.create(Registries.ENTITY_TYPE, CyberMate.MODID);

    public static final DeferredHolder<EntityType<?>, EntityType<CyberMateEntity>> CYBER_MATE = ENTITY_TYPE.register("cybermate",
            Suppliers.memoize(() -> EntityType.Builder.of(CyberMateEntity::new, MobCategory.MISC).sized(0.8f, 1.25f).build(ResourceLocation.fromNamespaceAndPath(CyberMate.MODID, "cybermate").toString())));


    public static void registerAttributes(BiConsumer<Supplier<? extends EntityType<? extends LivingEntity>>, Supplier<AttributeSupplier.Builder>> attributes) {
        attributes.accept(CYBER_MATE, CyberMateEntity::setCustomAttributes);
    }

    public static void registerSpawnPlacements() {
        SpawnPlacementsRegistry.register(CYBER_MATE, SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, CyberMateEntity::checkMobSpawnRules);
    }
}