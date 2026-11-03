package net.enderboy500.bellum.content;

import net.enderboy500.bellum.Bellum;
import net.enderboy500.enderlib.effect.BasicStatusEffect;
import net.enderboy500.enderlib.registry.template.EUnvariedRegistry;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;

public class BellumMobEffects {
    static EUnvariedRegistry registry = new EUnvariedRegistry(Bellum.MOD_ID);

    public static final Holder<MobEffect> BLEEDING = registry.registerEffect("bleeding", new BasicStatusEffect(MobEffectCategory.HARMFUL, 0x780606));
    public static final Holder<MobEffect> STUN = registry.registerEffect("stun", new BasicStatusEffect(MobEffectCategory.NEUTRAL, 0xFFE266));

    public static void loadMobEffects() {}
}