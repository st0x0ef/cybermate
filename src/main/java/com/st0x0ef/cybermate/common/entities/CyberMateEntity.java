package com.st0x0ef.cybermate.common.entities;

import com.st0x0ef.cybermate.CyberMate;
import com.st0x0ef.cybermate.common.network.SyncCyberMateData;
import com.st0x0ef.cybermate.common.registries.EntitiesRegistry;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.network.PacketDistributor;

import java.util.UUID;

public class CyberMateEntity extends PathfinderMob {
    private Player owner;

    public CyberMateEntity(EntityType<? extends PathfinderMob> entityType, Level level) {
        super(entityType, level);
    }

    public static CyberMateEntity create(Level level, Player owner) {
        CyberMateEntity entity = new CyberMateEntity(EntitiesRegistry.CYBER_MATE.get(), level);
        entity.setOwner(owner);
        return entity;
    }

    public static AttributeSupplier.Builder setCustomAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MOVEMENT_SPEED, 0.6)
                .add(Attributes.MAX_HEALTH, 80);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
    }

    @Override
    public void tick() {
        super.tick();

        if (this.shouldTryTeleportToOwner()) {
            this.teleportToOwner();
        } else {
            if (this.owner != null && this.distanceToSqr(this.owner) > 1.5) {
                this.getNavigation().moveTo(this.owner, 0.8);
            } else {
                this.getNavigation().stop();
            }
        }
    }

    public boolean shouldTryTeleportToOwner() {
        return this.owner != null && this.distanceToSqr(this.owner) > 64;
    }

    public void teleportToOwner() {
        Direction direction = this.owner.getNearestViewDirection().getOpposite();
        this.teleportTo(this.owner.getX() + direction.getStepX(), this.owner.getY() + direction.getStepY(), this.owner.getZ() + direction.getStepZ());
    }

    @Override
    protected boolean shouldDespawnInPeaceful() {
        return false;
    }

    public void setOwner(Player owner) {
        this.owner = owner;
    }

    public Player getOwner() {
        return this.owner;
    }
}
