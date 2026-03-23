package com.example.cheatmenu.mixin;

import com.example.cheatmenu.CheatState;
import net.minecraft.client.renderer.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(GameRenderer.class)
public class GameRendererMixin {

    // Extend pick/reach distance
    @ModifyArg(method = "pick", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/Player;pick(DFZ)Lnet/minecraft/world/phys/HitResult;"), index = 0)
    private double modifyReach(double original) {
        if (CheatState.reachEnabled) {
            return CheatState.reachDistance;
        }
        return original;
    }
}
