package net.enderboy500.bellum.content;

import net.enderboy500.bellum.Bellum;
import net.enderboy500.enderlib.api.registry.EUnvariedRegistry;
import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.minecraft.core.particles.SimpleParticleType;

public class BellumParticleTypes {
    static EUnvariedRegistry registry = new EUnvariedRegistry(Bellum.MOD_ID);

    public static final SimpleParticleType ANCHOR_SWEEP = registry.registerParticleType("anchor_sweep", FabricParticleTypes.simple(true));
    public static final SimpleParticleType SHOCKWAVE = registry.registerParticleType("shockwave", FabricParticleTypes.simple(true));

    public static void loadParticleTypes() {}
}
