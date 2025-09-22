package com.st0x0ef.cybermate.common.entities.goal;

import java.util.EnumSet;
import javax.annotation.Nullable;

import com.st0x0ef.cybermate.common.entities.CyberMateEntity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.Goal.Flag;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.GroundPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.pathfinder.PathType;

public class FollowPlayerGoal extends Goal {
    private final CyberMateEntity cyberMate;
    private Player owner;
    private final double speedModifier;
    private final PathNavigation navigation;
    private int timeToRecalcPath;
    private final float stopDistance;
    private final float startDistance;
    private float oldWaterCost;

    public FollowPlayerGoal(CyberMateEntity cyberMate, Player owner, double speedModifier, float startDistance, float stopDistance) {
        this.cyberMate = cyberMate;
        this.owner = owner;
        this.speedModifier = speedModifier;
        this.navigation = cyberMate.getNavigation();
        this.startDistance = startDistance;
        this.stopDistance = stopDistance;
        this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
        if (!(cyberMate.getNavigation() instanceof GroundPathNavigation) && !(cyberMate.getNavigation() instanceof FlyingPathNavigation)) {
            throw new IllegalArgumentException("Unsupported mob type for FollowOwnerGoal");
        }
    }

    public boolean canUse() {
        if (owner == null || this.cyberMate == null || this.cyberMate.isFullyFrozen()) {
            return false;
        } else return !(this.cyberMate.distanceToSqr(owner) < (double) (this.startDistance * this.startDistance));
    }

    public boolean canContinueToUse() {
        if (this.navigation.isDone() || this.owner == null) {
            return false;
        } else {
            return !this.cyberMate.isFullyFrozen() && !(this.cyberMate.distanceToSqr(this.owner) <= (double) (this.stopDistance * this.stopDistance));
        }
    }

    public void start() {
        this.timeToRecalcPath = 0;
        this.oldWaterCost = this.cyberMate.getPathfindingMalus(PathType.WATER);
        this.cyberMate.setPathfindingMalus(PathType.WATER, 0.0F);
    }

    public void stop() {
        this.owner = null;
        this.navigation.stop();
        this.cyberMate.setPathfindingMalus(PathType.WATER, this.oldWaterCost);
    }

    public void tick() {
        boolean flag = this.cyberMate.shouldTryTeleportToOwner();
        if (!flag) {
            this.cyberMate.getLookControl().setLookAt(this.owner, 10.0F, (float)this.cyberMate.getMaxHeadXRot());
        }

        if (--this.timeToRecalcPath <= 0) {
            this.timeToRecalcPath = this.adjustedTickDelay(10);
            if (flag) {
                this.cyberMate.teleportToOwner();
            } else {
                this.navigation.moveTo(this.owner, this.speedModifier);
            }
        }

    }
}
