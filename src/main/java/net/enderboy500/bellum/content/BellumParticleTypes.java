package net.enderboy500.bellum.content;

import net.enderboy500.bellum.Bellum;
import net.enderboy500.enderlib.registry.template.EUnvariedRegistry;
import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.minecraft.core.particles.SimpleParticleType;

public class BellumParticleTypes {
    static EUnvariedRegistry registry = new EUnvariedRegistry(Bellum.MOD_ID);

    public static final SimpleParticleType CIPHERED_SWEEP = registry.registerParticleType("ciphered_sweep", FabricParticleTypes.simple(true));
    public static final SimpleParticleType SOUL_SWEEP = registry.registerParticleType("soul_sweep", FabricParticleTypes.simple(true));
    public static final SimpleParticleType ANCHOR_SWEEP = registry.registerParticleType("anchor_sweep", FabricParticleTypes.simple(true));
    public static final SimpleParticleType SHOCKWAVE = registry.registerParticleType("shockwave", FabricParticleTypes.simple(true));
    public static final SimpleParticleType FOOTSTEPS = registry.registerParticleType("footsteps", FabricParticleTypes.simple(true));
    public static final SimpleParticleType SAFE_INDICATOR = registry.registerParticleType("safe_indicator", FabricParticleTypes.simple(true));
    public static final SimpleParticleType DANGER_INDICATOR = registry.registerParticleType("danger_indicator", FabricParticleTypes.simple(true));

    public static void loadParticleTypes() {}
}
