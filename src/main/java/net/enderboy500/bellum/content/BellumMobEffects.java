package net.enderboy500.bellum.content;

import net.enderboy500.bellum.Bellum;
import net.enderboy500.bellum.util.BasicMobEffect;
import net.enderboy500.enderlib.api.registry.EUnvariedRegistry;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;

public class BellumMobEffects {
    static EUnvariedRegistry registry = new EUnvariedRegistry(Bellum.MOD_ID);

    public static final Holder<MobEffect> BLEEDING = registry.registerEffect("bleeding", new BasicMobEffect(MobEffectCategory.HARMFUL, 0x780606));
    public static final Holder<MobEffect> STUN = registry.registerEffect("stun", new BasicMobEffect(MobEffectCategory.NEUTRAL, 0xFFE266));

    public static void loadMobEffects() {}
}