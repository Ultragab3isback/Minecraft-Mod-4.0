package com.example.cheatmenu;

import com.mojang.blaze3d.vertex.PoseStack;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.*;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class EspRenderer {

    public static void register() {
        WorldRenderEvents.AFTER_ENTITIES.register(EspRenderer::onRender);
    }

    private static void onRender(WorldRenderContext ctx) {
        if (!CheatState.chestEspEnabled) return;

        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null || mc.player == null) return;

        Level level = mc.level;
        Vec3 cam = ctx.camera().getPosition();
        PoseStack poseStack = ctx.matrixStack();
        MultiBufferSource.BufferSource bufferSource = mc.renderBuffers().bufferSource();

        for (BlockEntity be : level.blockEntityList) {
            float r, g, b;
            if (be instanceof ChestBlockEntity || be instanceof TrappedChestBlockEntity || be instanceof BarrelBlockEntity) {
                r = 1f; g = 0.8f; b = 0f; // gold for chests
            } else if (be instanceof EnderChestBlockEntity) {
                r = 0.6f; g = 0f; b = 1f; // purple for ender chests
            } else if (be instanceof ShulkerBoxBlockEntity) {
                r = 1f; g = 0.4f; b = 0.8f; // pink for shulkers
            } else {
                continue;
            }

            BlockPos pos = be.getBlockPos();
            double dx = pos.getX() - cam.x;
            double dy = pos.getY() - cam.y;
            double dz = pos.getZ() - cam.z;

            poseStack.pushPose();
            poseStack.translate(dx, dy, dz);
            var buffer = bufferSource.getBuffer(RenderType.lines());
            LevelRenderer.renderLineBox(poseStack, buffer, 0, 0, 0, 1, 1, 1, r, g, b, 1.0f);
            poseStack.popPose();
        }

        bufferSource.endBatch(RenderType.lines());
    }
}
