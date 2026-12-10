package com.au.ukball.reqireszine.testmod.om.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.world.entity.monster.EnderMan;
import net.minecraft.world.level.pathfinder.PathType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EnderMan.class)
public abstract class EnderManMixin {

    // Pick a fight with anyone in sight, pumpkin or not
    @ModifyReturnValue(method = "isBeingStaredBy", at = @At("RETURN"))
    private boolean ambush(boolean original) {
        return ((EnderMan) (Object) this).getTarget() == null || original;
    }

    // Water and rain no longer hurt
    @ModifyReturnValue(method = "isSensitiveToWater", at = @At("RETURN"))
    private boolean waterproof(boolean original) {
        return false;
    }

    // Stop avoiding water when pathfinding
    @Inject(method = "<init>", at = @At("TAIL"))
    private void allowSwimming(CallbackInfo ci) {
        ((EnderMan) (Object) this).setPathfindingMalus(PathType.WATER, 0.0F);
    }
}
