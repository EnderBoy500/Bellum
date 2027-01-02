package net.enderboy500.bellum.util;

import com.mojang.serialization.Codec;
import net.enderboy500.bellum.Bellum;
import net.enderboy500.bellum.util.component.KunaiEffectComponent;
import net.enderboy500.enderlib.api.registry.EUnvariedRegistry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.resources.Identifier;

public class BellumDataComponents {
    static EUnvariedRegistry registry = new EUnvariedRegistry(Bellum.MOD_ID);

    public static final DataComponentType<Float> KUNAI_ATTACK_DAMAGE = registry.registerDataComponent("kunai_attack_damage",
            builder -> builder.persistent(Codec.FLOAT).networkSynchronized(ByteBufCodecs.FLOAT));
    public static final DataComponentType<KunaiEffectComponent> KUNAI_EFFECT = registry.registerDataComponent("kunai_effect",
            builder -> builder.persistent(KunaiEffectComponent.CODEC).networkSynchronized(KunaiEffectComponent.PACKET_CODEC));
    public static final DataComponentType<Identifier> ANCHOR_CHAIN = registry.registerDataComponent("achor_chain",
            builder -> builder.persistent(Identifier.CODEC).networkSynchronized(Identifier.STREAM_CODEC));
    public static final DataComponentType<Identifier> TRIDENT_TEXTURE = registry.registerDataComponent("trident_texture",
            builder -> builder.persistent(Identifier.CODEC).networkSynchronized(Identifier.STREAM_CODEC));
    public static final DataComponentType<Integer> COOLDOWN = registry.registerDataComponent("cooldown",
            Codec.INT, ByteBufCodecs.INT);


    public static void loadDataComponents() {}
}
