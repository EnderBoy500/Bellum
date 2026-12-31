package net.enderboy500.bellum.client;

import net.enderboy500.bellum.client.entity.BellumEntityModelLayers;
import net.enderboy500.bellum.client.entity.renderer.HellforkRenderer;
import net.enderboy500.bellum.client.entity.renderer.PitchforkRenderer;
import net.enderboy500.bellum.client.entity.renderer.ThrownAnchorRenderer;
import net.enderboy500.bellum.client.entity.renderer.ThrownKunaiRenderer;
import net.enderboy500.bellum.client.event.BellumClientEvents;
import net.enderboy500.bellum.client.particle.ShockwaveParticle;
import net.enderboy500.bellum.content.BellumEntities;
import net.enderboy500.bellum.content.BellumParticleTypes;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.particle.v1.ParticleProviderRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.model.object.projectile.TridentModel;
import net.minecraft.client.particle.AttackSweepParticle;
import net.minecraft.client.renderer.entity.EntityRenderers;

public class BellumClient implements ClientModInitializer {
    private int tick = 0;

    @Override
    public void onInitializeClient() {
        EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, BellumEntities.THROWN_KUNAI, ThrownKunaiRenderer::new);
        EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, BellumEntities.ANCHOR_ENTITY, ThrownAnchorRenderer::new);
        EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, BellumEntities.HELLFORK_ENTITY, HellforkRenderer::new);
        EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, BellumEntities.PITCHFORK_ENTITY, PitchforkRenderer::new);
        ModelLayerRegistry.registerModelLayer(BellumEntityModelLayers.HELLFORK, TridentModel::createLayer);
        ModelLayerRegistry.registerModelLayer(BellumEntityModelLayers.PITCHFORK, TridentModel::createLayer);

        ParticleProviderRegistry.getInstance().register(BellumParticleTypes.ANCHOR_SWEEP, AttackSweepParticle.Provider::new);
        ParticleProviderRegistry.getInstance().register(BellumParticleTypes.SHOCKWAVE, ShockwaveParticle.Provider::new);

        ClientTickEvents.END_CLIENT_TICK.register(BellumClientEvents::onEndTick);
    }
}
