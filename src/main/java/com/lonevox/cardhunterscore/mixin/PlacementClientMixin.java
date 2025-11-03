package com.lonevox.cardhunterscore.mixin;

import com.lonevox.cardhunterscore.BlockTarget;
import net.createmod.catnip.placement.PlacementClient;
import net.minecraft.core.BlockPos;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlacementClient.class)
public abstract class PlacementClientMixin {
    @Shadow
    static void setTarget(@Nullable BlockPos target) {}

    @Inject(method = "tick", at = @At(value = "INVOKE", target = "Lnet/createmod/catnip/placement/PlacementClient;checkHelpers()V", shift = At.Shift.AFTER))
    private static void cardhunterscore$tick(CallbackInfo ci) {
        if (BlockTarget.blockTarget != null) {
            setTarget(BlockTarget.blockTarget);
        }
    }
}
