package net.enderboy500.bellum.util.event;

import net.enderboy500.bellum.Bellum;
import net.enderboy500.enderlib.registry.template.EUnvariedRegistry;
import net.minecraft.sounds.SoundEvent;

public class BellumSoundEvents {
    static EUnvariedRegistry registry = new EUnvariedRegistry(Bellum.MOD_ID);

    public static final SoundEvent SOUL_SWEEP_ATTACK = registry.registerSound("soul_sweep_attack");

    public static void loadSoundEvents() {}
}
