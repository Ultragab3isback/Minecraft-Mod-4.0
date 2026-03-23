package com.example.cheatmenu.mixin;

import com.example.cheatmenu.CheatState;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LocalPlayer.class)
public class LocalPlayerMixin {

    // No fall damage
    @Inject(method = "causeFallDamage", at = @At("HEAD"), cancellable = true)
    private void noFall(float fallDistance, float multiplier, net.minecraft.world.damagesource.DamageSource source, CallbackInfoReturnable<Boolean> cir) {
        if (CheatState.noFallEnabled) {
            cir.setReturnValue(false);
        }
    }

    // Jesus — walk on water by cancelling downward movement when on liquid surface
    @Inject(method = "move", at = @At("HEAD"))
    private void jesusMove(MoverType type, Vec3 movement, CallbackInfo ci) {
        LocalPlayer self = (LocalPlayer) (Object) this;
        if (!CheatState.jesusEnabled) return;
        if (self.isInWater() || self.isInLava()) {
            self.setDeltaMovement(self.getDeltaMovement().x, 0.1, self.getDeltaMovement().z);
            self.fallDistance = 0;
        }
    }

    // Freecam — detach camera position each tick
    @Inject(method = "tick", at = @At("HEAD"))
    private void freecamTick(CallbackInfo ci) {
        LocalPlayer self = (LocalPlayer) (Object) this;
        if (!CheatState.freecamEnabled) {
            CheatState.freecamActive = false;
            return;
        }
        if (!CheatState.freecamActive) {
            // Snapshot current position on first activation
            CheatState.freecamX = self.getX();
            CheatState.freecamY = self.getY();
            CheatState.freecamZ = self.getZ();
            CheatState.freecamYaw = self.getYRot();
            CheatState.freecamPitch = self.getXRot();
            CheatState.freecamActive = true;
        }
        // Freeze the actual player body in place
        self.setPos(CheatState.freecamX, CheatState.freecamY, CheatState.freecamZ);
        self.setDeltaMovement(Vec3.ZERO);
    }
}
