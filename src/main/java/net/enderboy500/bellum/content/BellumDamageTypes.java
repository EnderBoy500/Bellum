package net.enderboy500.bellum.content;

import net.enderboy500.bellum.Bellum;
import net.enderboy500.enderlib.registry.template.EUnvariedRegistry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.damagesource.DamageType;

public class BellumDamageTypes {
    static EUnvariedRegistry registry = new EUnvariedRegistry(Bellum.MOD_ID);

    public static final ResourceKey<DamageType> DRAINED_SOUL = registry.registerDamageType("drained_soul");
    public static final ResourceKey<DamageType> REFLECTED = registry.registerDamageType("reflected");
    public static final ResourceKey<DamageType> STABBED = registry.registerDamageType("stabbed");

    public static void loadDamageTypes() {}
}
