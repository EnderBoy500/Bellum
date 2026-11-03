package net.enderboy500.bellum.util;

import com.mojang.serialization.Codec;
import net.enderboy500.bellum.Bellum;
import net.enderboy500.bellum.util.component.KunaiEffectComponent;
import net.enderboy500.enderlib.registry.template.EUnvariedRegistry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;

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
    public static DataComponentType<ItemStack> PASSIVE_LENS = registry.registerDataComponent("passive_lens", itemStackBuilder -> itemStackBuilder.persistent(ItemStack.CODEC).networkSynchronized(ItemStack.STREAM_CODEC));
    public static DataComponentType<ItemStack> ACTIVE_LENS = registry.registerDataComponent("active_lens", itemStackBuilder -> itemStackBuilder.persistent(ItemStack.CODEC).networkSynchronized(ItemStack.STREAM_CODEC));
    public static DataComponentType<Identifier> SHADER_EFFECT = registry.registerDataComponent("shader_effect", itemStackBuilder -> itemStackBuilder.persistent(Identifier.CODEC).networkSynchronized(Identifier.STREAM_CODEC));

    public static void loadDataComponents() {}
}
