package net.enderboy500.bellum.client.event;

import net.enderboy500.bellum.Bellum;
import net.enderboy500.bellum.content.BellumExperimentalContent;
import net.enderboy500.bellum.content.BellumItems;
import net.enderboy500.bellum.util.BellumDataComponents;
import net.enderboy500.bellum.util.BellumTags;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.registry.SculkSensorFrequencyRegistry;
import net.fabricmc.fabric.api.util.TriState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.SculkBehaviour;
import net.minecraft.world.level.block.SculkSensorBlock;
import net.minecraft.world.level.gameevent.vibrations.VibrationSystem;
import net.minecraft.world.level.levelgen.Column;

import java.util.OptionalInt;

public class SeekingEvent {
    public static void init() {
        ClientTickEvents.END_WORLD_TICK.register(new Tick());
        OutlineEntityEvent.EVENT.register(new Outline());
        OutlineEntityEvent.EVENT.register(new Echo());
    }

    private static final Minecraft client = Minecraft.getInstance();

    public static float xrayDistance = 0;
    public static float echoDistance = 0;

    private static class Tick implements ClientTickEvents.EndWorldTick {
        @Override
        public void onEndTick(ClientLevel level) {
            xrayDistance = client.player != null && !client.player.isSpectator() ? 16 : 0;
            echoDistance = client.player != null && !client.player.isSpectator() ? 24 : 0;
        }
    }

    private static class Outline implements OutlineEntityEvent {
        @Override
        public OutlineData getOutlineData(Entity entity) {
            if (Bellum.experimentalEnabled) {
                if (xrayDistance > 0) {
                    Player player = client.player;
                    if (player != null && entity instanceof LivingEntity living && !living.isInvisible()) {
                        if (entity.distanceTo(player) < xrayDistance && player.getItemBySlot(EquipmentSlot.HEAD).is(BellumExperimentalContent.GOGGLES) && player.getItemBySlot(EquipmentSlot.HEAD).get(BellumDataComponents.ACTIVE_LENS) != null && player.getItemBySlot(EquipmentSlot.HEAD).get(BellumDataComponents.ACTIVE_LENS).is(BellumExperimentalContent.SPECTRAL_LENS) && living != player && !living.getType().is(BellumTags.SOULLESS)) {
                            return outlineData(living);
                        }
                    }
                }
            }
            return null;
        }
    }

    private static class Echo implements OutlineEntityEvent {
        @Override
        public OutlineData getOutlineData(Entity entity) {
            if (Bellum.experimentalEnabled) {
                if (echoDistance > 0) {
                    Player player = client.player;
                    if (player != null && entity instanceof LivingEntity living && !living.isInvisible()) {
                        if (entity.distanceTo(player) < echoDistance && player.getItemBySlot(EquipmentSlot.HEAD).is(BellumExperimentalContent.GOGGLES) && player.getItemBySlot(EquipmentSlot.HEAD).get(BellumDataComponents.ACTIVE_LENS) != null && player.getItemBySlot(EquipmentSlot.HEAD).get(BellumDataComponents.ACTIVE_LENS).is(BellumExperimentalContent.ECHO_LENS) && living != player && living.hasMovedHorizontallyRecently()) {

                            return new OutlineData(TriState.TRUE, OptionalInt.of(DyeColor.CYAN.getTextureDiffuseColor()));
                        }
                    }
                }
            }
            return null;
        }
    }

    private static OutlineEntityEvent.OutlineData outlineData(LivingEntity living) {
        if (!living.getType().isAllowedInPeaceful()) return new OutlineEntityEvent.OutlineData(TriState.TRUE, OptionalInt.of(DyeColor.RED.getTextureDiffuseColor()));
        else if (living.getType() == EntityType.PLAYER) return new OutlineEntityEvent.OutlineData(TriState.TRUE, OptionalInt.of(DyeColor.BLUE.getTextureDiffuseColor()));
        else return new OutlineEntityEvent.OutlineData(TriState.TRUE, OptionalInt.of(DyeColor.LIME.getTextureDiffuseColor()));
    }
}