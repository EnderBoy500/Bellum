package net.enderboy500.bellum.client;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

import java.util.ArrayList;
import java.util.List;

public class TinkererHud {
    public static void render(GuiGraphicsExtractor context, DeltaTracker renderTickCounter) {
        Minecraft client = Minecraft.getInstance();
        Player player = client.player;
        if (player == null) return;
        HitResult hitResult = client.hitResult;
        if (hitResult != null && hitResult.getType() == HitResult.Type.BLOCK && client.level != null) {
            BlockPos blockPos = ((BlockHitResult)hitResult).getBlockPos();
            if (!client.level.getBlockState(blockPos).isAir()) return;
            List<Component> components = new ArrayList<>();
            components.set(0, Component.literal(blockPos.toShortString()));
            int sw = client.getWindow().getGuiScaledWidth();
            int sh = client.getWindow().getGuiScaledHeight();
            int x = sw/2;
            int y = sh/2;
        }
    }
}
