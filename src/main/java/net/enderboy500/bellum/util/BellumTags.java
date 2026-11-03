package net.enderboy500.bellum.util;

import net.enderboy500.bellum.Bellum;
import net.enderboy500.enderlib.registry.template.EUnvariedRegistry;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.block.Block;

public class BellumTags {
    static EUnvariedRegistry registry = new EUnvariedRegistry(Bellum.MOD_ID);
    
    public static final TagKey<Item> BELLUM_ITEMS = registry.registerItemTags("bellum_items");

    public static final TagKey<Item> SICKLES = registry.registerItemTags("sickles");
    public static final TagKey<Item> SCYTHES = registry.registerItemTags("scythes");
    public static final TagKey<Item> DAGGERS = registry.registerItemTags("daggers");
    public static final TagKey<Item> KUNAIS = registry.registerItemTags("kunais");
    public static final TagKey<Item> BATTLE_AXE = registry.registerItemTags("battle_axes");
    public static final TagKey<Item> NAGINATA = registry.registerItemTags("naginata");
    public static final TagKey<Item> SCRIBE = registry.registerItemTags("scribes");

    public static final TagKey<Item> PASSIVE_LENS = registry.registerItemTags("passive_lens");
    public static final TagKey<Item> ACTIVE_LENS = registry.registerItemTags("active_lens");

    public static final TagKey<Block> SCRIBE_MINEABLE = registry.registerBlockTags("scribe_mineable");
    public static final TagKey<Block> SILKTOUCH_WITH_SCRIBE_BLACKLIST = registry.registerBlockTags("silktouch_with_scribe_blacklist");

    public static final TagKey<Item> SHIELD_ENCHANTABLE = registry.registerItemTags("shield_enchantable");
    public static final TagKey<Item> REAPING_ENCHANTABLE = registry.registerItemTags("reaping_enchantable");
    public static final TagKey<Item> REELING_ENCHANTABLE = registry.registerItemTags("reeling_enchantable");
    public static final TagKey<Item> SHOCKWAVE_ENCHANTABLE = registry.registerItemTags("shockwave_enchantable");
    public static final TagKey<Item> ROCKET_BOOST_ENCHANTABLE = registry.registerItemTags("rocket_boost_enchantable");

    public static final TagKey<Item> ATTUNING_DROPPING_WEAPON = registry.registerItemTags("attuning_dropping_weapon");
    public static final TagKey<Item> SHOCKWAVE_DROPPING_WEAPON = registry.registerItemTags("shockwave_dropping_weapon");

    public static final TagKey<EntityType<?>> DROPS_ATTUNING = registry.registerEntityTags("drops_attuning");
    public static final TagKey<EntityType<?>> DROPS_SHOCKWAVE = registry.registerEntityTags("drop_shockwave");
    public static final TagKey<EntityType<?>> SOULLESS = registry.registerEntityTags("soulless");


    public static final TagKey<Enchantment> INCOMPATIBLE_WITH_ATTUNING = TagKey.create(Registries.ENCHANTMENT, Bellum.id("incompatible_with_attuning"));
    public static final TagKey<Enchantment> INCOMPATIBLE_WITH_REELING = TagKey.create(Registries.ENCHANTMENT, Bellum.id("incompatible_with_reeling"));
    public static final TagKey<Enchantment> INCOMPATIBLE_WITH_REAPING = TagKey.create(Registries.ENCHANTMENT, Bellum.id("incompatible_with_reaping"));
    public static final TagKey<Enchantment> INCOMPATIBLE_WITH_SHOCKWAVE = TagKey.create(Registries.ENCHANTMENT, Bellum.id("incompatible_with_shockwave"));
    public static final TagKey<Enchantment> DROPPED_BY_ELDER_GUARDIAN = TagKey.create(Registries.ENCHANTMENT, Bellum.id("dropped_by_elder_guardian"));
    public static final TagKey<Enchantment> DROPPED_BY_DROWNED = TagKey.create(Registries.ENCHANTMENT, Bellum.id("dropped_by_drowned"));

    public static void loadTags() {}
}
