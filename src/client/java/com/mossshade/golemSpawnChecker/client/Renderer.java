package com.mossshade.golemSpawnChecker.client;

import net.fabricmc.fabric.api.client.rendering.v1.world.WorldExtractionContext;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.*;
import net.minecraft.client.render.debug.DebugRenderer;
import net.minecraft.client.render.debug.VillageSectionsDebugRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.debug.gizmo.GizmoDrawing;

import java.util.Set;

public class Renderer {
    private static final MinecraftClient client = MinecraftClient.getInstance();

    public static void renderRenderContext(WorldRenderContext ctx) {
        if (client.world == null || client.player == null) return;

        MatrixStack matrices = ctx.matrices();
        if (matrices == null) return;

        VertexConsumerProvider.Immediate vertexConsumers = client.getBufferBuilders().getEntityVertexConsumers();
        // Get valid Iron Golem spawn positions
        Set<BlockPos> spawnPositions = SpawnPositionTracker.getValidSpawnPositions();
        for (BlockPos pos : spawnPositions) {
            drawDebugBox(matrices, vertexConsumers, pos);
        }

        vertexConsumers.draw(); // Flush rendering
    }

    private static void drawDebugBox(MatrixStack matrices, VertexConsumerProvider vertexConsumers, BlockPos pos) {
        matrices.push();

        //Offset isn't needed anymore with the new rendering system - just use world coords directly
        double x = pos.getX();
        double y = pos.getY();
        double z = pos.getZ();

        Box box = new Box(x, y, z, x + 1, y + 1, z + 1);
        GizmoDrawing.box(box, DrawStyle.filled(ColorHelper.fromFloats(0.5f, 0.5f, 0.3f, 0.5f)));

        matrices.pop();
    }
}
