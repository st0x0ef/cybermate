package com.st0x0ef.cybermate.common.items;

import com.st0x0ef.cybermate.CyberMate;
import com.st0x0ef.cybermate.common.entities.CyberMateEntity;
import com.st0x0ef.cybermate.common.network.SyncCyberMateData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.network.PacketDistributor;

public class CyberMateItem extends Item {
    public CyberMateItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        if (context.getLevel() instanceof ServerLevel serverLevel) {
            CyberMateEntity entity = CyberMateEntity.create(serverLevel, context.getPlayer());
            entity.setPos(context.getClickLocation());

            serverLevel.addFreshEntity(entity);

            PacketDistributor.sendToAllPlayers(new SyncCyberMateData(context.getPlayer().getUUID(), entity.getId()));

            return InteractionResult.CONSUME;
        }

        return InteractionResult.SUCCESS;
    }
}
