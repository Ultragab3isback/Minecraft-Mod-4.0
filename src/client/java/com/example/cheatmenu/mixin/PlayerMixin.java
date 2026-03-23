package com.example.cheatmenu.mixin;

import com.example.cheatmenu.CheatState;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.entity.*;
import net.minecraft.world.phys.AABB;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EntityRenderer.class)
public class PlayerMixin {

    // We use EntityRenderer as a hook to inject ESP rendering after each entity render
    @Inject(method = "render", at = @At("TAIL"))
    private void onRenderEntity(Entity entity, float yaw, float partialTick, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, CallbackInfo ci) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || entity == mc.player) return;

        if (CheatState.playerEspEnabled && entity instanceof Player) {
            renderEspBox(entity, poseStack, bufferSource, 0xFF0000FF); // blue for players
        }
    }

    private void renderEspBox(Entity entity, PoseStack poseStack, MultiBufferSource bufferSource, int color) {
        // Draw a simple glowing outline box around the entity using the level renderer debug approach
        // This is a lightweight approximation using the entity's bounding box
        AABB box = entity.getBoundingBox().move(-entity.getX(), -entity.getY(), -entity.getZ());
        var buffer = bufferSource.getBuffer(net.minecraft.client.renderer.RenderType.lines());
        poseStack.pushPose();
        float r = ((color >> 16) & 0xFF) / 255f;
        float g = ((color >> 8) & 0xFF) / 255f;
        float b = (color & 0xFF) / 255f;
        net.minecraft.client.renderer.LevelRenderer.renderLineBox(poseStack, buffer,
                box.minX, box.minY, box.minZ,
                box.maxX, box.maxY, box.maxZ,
                r, g, b, 1.0f);
        poseStack.popPose();
    }
}
