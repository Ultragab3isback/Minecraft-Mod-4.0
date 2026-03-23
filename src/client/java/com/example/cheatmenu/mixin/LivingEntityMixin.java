package com.example.cheatmenu.mixin;

import com.example.cheatmenu.CheatState;
import net.minecraft.client.Minecraft;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public class LivingEntityMixin {

    // Invincibility — cancel all incoming damage for the local player
    @Inject(method = "hurt", at = @At("HEAD"), cancellable = true)
    private void onHurt(DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir) {
        LivingEntity self = (LivingEntity) (Object) this;
        Minecraft mc = Minecraft.getInstance();
        if (CheatState.invincibilityEnabled && mc.player != null && self == mc.player) {
            cir.setReturnValue(false);
        }
    }

    // Extra damage — multiply damage when the local player is the attacker
    @ModifyArg(method = "hurt", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;getDamageAfterArmorAbsorb(Lnet/minecraft/world/damagesource/DamageSource;F)F"), index = 1)
    private float multiplyDamage(DamageSource source, float amount) {
        Minecraft mc = Minecraft.getInstance();
        LivingEntity self = (LivingEntity) (Object) this;
        if (CheatState.extraDamageEnabled && mc.player != null
                && source.getEntity() == mc.player
                && self != mc.player) {
            return amount * CheatState.extraDamageMultiplier;
        }
        return amount;
    }
}
