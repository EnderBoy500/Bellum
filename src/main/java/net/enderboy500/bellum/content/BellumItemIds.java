package net.enderboy500.bellum.content;

import net.enderboy500.bellum.Bellum;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

public class BellumItemIds {
    public static final ResourceKey<Item> WOODEN_SICKLE = create("wooden_sickle");
    public static final ResourceKey<Item> STONE_SICKLE = create("stone_sickle");
    public static final ResourceKey<Item> COPPER_SICKLE = create("copper_sickle");
    public static final ResourceKey<Item> IRON_SICKLE = create("iron_sickle");
    public static final ResourceKey<Item> GOLDEN_SICKLE = create("golden_sickle");
    public static final ResourceKey<Item> DIAMOND_SICKLE = create("diamond_sickle");
    public static final ResourceKey<Item> NETHERITE_SICKLE = create("netherite_sickle");

    public static final ResourceKey<Item> WOODEN_SCYTHE = create("wooden_scythe");
    public static final ResourceKey<Item> STONE_SCYTHE = create("stone_scythe");
    public static final ResourceKey<Item> COPPER_SCYTHE = create("copper_scythe");
    public static final ResourceKey<Item> IRON_SCYTHE = create("iron_scythe");
    public static final ResourceKey<Item> GOLDEN_SCYTHE = create("golden_scythe");
    public static final ResourceKey<Item> DIAMOND_SCYTHE = create("diamond_scythe");
    public static final ResourceKey<Item> NETHERITE_SCYTHE = create("netherite_scythe");

    public static final ResourceKey<Item> WOODEN_DAGGER = create("wooden_dagger");
    public static final ResourceKey<Item> STONE_DAGGER = create("stone_dagger");
    public static final ResourceKey<Item> COPPER_DAGGER = create("copper_dagger");
    public static final ResourceKey<Item> IRON_DAGGER = create("iron_dagger");
    public static final ResourceKey<Item> GOLDEN_DAGGER = create("golden_dagger");
    public static final ResourceKey<Item> DIAMOND_DAGGER = create("diamond_dagger");
    public static final ResourceKey<Item> NETHERITE_DAGGER = create("netherite_dagger");

    public static final ResourceKey<Item> WOODEN_KUNAI = create("wooden_kunai");
    public static final ResourceKey<Item> STONE_KUNAI = create("stone_kunai");
    public static final ResourceKey<Item> COPPER_KUNAI = create("copper_kunai");
    public static final ResourceKey<Item> IRON_KUNAI = create("iron_kunai");
    public static final ResourceKey<Item> GOLDEN_KUNAI = create("golden_kunai");
    public static final ResourceKey<Item> DIAMOND_KUNAI = create("diamond_kunai");
    public static final ResourceKey<Item> NETHERITE_KUNAI = create("netherite_kunai");

    public static final ResourceKey<Item> WOODEN_BATTLE_AXE = create("wooden_battle_axe");
    public static final ResourceKey<Item> STONE_BATTLE_AXE = create("stone_battle_axe");
    public static final ResourceKey<Item> COPPER_BATTLE_AXE = create("copper_battle_axe");
    public static final ResourceKey<Item> IRON_BATTLE_AXE = create("iron_battle_axe");
    public static final ResourceKey<Item> GOLDEN_BATTLE_AXE = create("golden_battle_axe");
    public static final ResourceKey<Item> DIAMOND_BATTLE_AXE = create("diamond_battle_axe");
    public static final ResourceKey<Item> NETHERITE_BATTLE_AXE = create("netherite_battle_axe");

    public static final ResourceKey<Item> HELLFORK = create("hellfork");
    public static final ResourceKey<Item> PITCHFORK = create("pitchfork");
    public static final ResourceKey<Item> ANCHOR = create("anchor");

    public static final ResourceKey<Item> HELLFORK_UPGRADE_SMITHING_TEMPLATE = create("hellfork_upgrade_smithing_template");

    public static final ResourceKey<Item> WOODEN_LONGSWORD = create("wooden_longsword");
    public static final ResourceKey<Item> STONE_LONGSWORD = create("stone_longsword");
    public static final ResourceKey<Item> COPPER_LONGSWORD = create("copper_longsword");
    public static final ResourceKey<Item> IRON_LONGSWORD = create("iron_longsword");
    public static final ResourceKey<Item> GOLDEN_LONGSWORD = create("golden_longsword");
    public static final ResourceKey<Item> DIAMOND_LONGSWORD = create("diamond_longsword");
    public static final ResourceKey<Item> NETHERITE_LONGSWORD = create("netherite_longsword");

    public static final ResourceKey<Item> COPPER_SCRIBE = create("copper_scribe");
    public static final ResourceKey<Item> IRON_SCRIBE = create("iron_scribe");
    public static final ResourceKey<Item> GOLDEN_SCRIBE = create("golden_scribe");
    public static final ResourceKey<Item> NETHERITE_SCRIBE = create("netherite_scribe");

    private static ResourceKey<Item> create(final String id) {
        return ResourceKey.create(Registries.ITEM, Bellum.id(id));
    }
}
