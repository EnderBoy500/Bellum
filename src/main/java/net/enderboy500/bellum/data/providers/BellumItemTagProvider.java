package net.enderboy500.bellum.data.providers;

import net.enderboy500.bellum.content.BellumItemIds;
import net.enderboy500.bellum.util.BellumTags;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.references.ItemIds;
import net.minecraft.tags.ItemTags;

import java.util.concurrent.CompletableFuture;

public class BellumItemTagProvider extends FabricTagsProvider.ItemTagsProvider {
    public BellumItemTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        builder(BellumTags.BELLUM_ITEMS)
                .add(BellumItemIds.HELLFORK)
                .add(BellumItemIds.HELLFORK_UPGRADE_SMITHING_TEMPLATE)
                .add(BellumItemIds.ANCHOR)

                .addTag(BellumTags.SICKLES)
                .addTag(BellumTags.SCYTHES)
                .addTag(BellumTags.DAGGERS)
                .addTag(BellumTags.KUNAIS)
                .addTag(BellumTags.BATTLE_AXE)
                .addTag(BellumTags.LONGSWORDS)
                .addTag(BellumTags.SCRIBE)
        ;

        builder(BellumTags.SICKLES)
                .add(BellumItemIds.WOODEN_SICKLE)
                .add(BellumItemIds.STONE_SICKLE)
                .add(BellumItemIds.COPPER_SICKLE)
                .add(BellumItemIds.IRON_SICKLE)
                .add(BellumItemIds.GOLDEN_SICKLE)
                .add(BellumItemIds.DIAMOND_SICKLE)
                .add(BellumItemIds.NETHERITE_SICKLE)
        ;
        builder(BellumTags.SCYTHES)
                .add(BellumItemIds.WOODEN_SCYTHE)
                .add(BellumItemIds.STONE_SCYTHE)
                .add(BellumItemIds.COPPER_SCYTHE)
                .add(BellumItemIds.IRON_SCYTHE)
                .add(BellumItemIds.GOLDEN_SCYTHE)
                .add(BellumItemIds.DIAMOND_SCYTHE)
                .add(BellumItemIds.NETHERITE_SCYTHE)
        ;
        builder(BellumTags.DAGGERS)
                .add(BellumItemIds.WOODEN_DAGGER)
                .add(BellumItemIds.STONE_DAGGER)
                .add(BellumItemIds.COPPER_DAGGER)
                .add(BellumItemIds.IRON_DAGGER)
                .add(BellumItemIds.GOLDEN_DAGGER)
                .add(BellumItemIds.DIAMOND_DAGGER)
                .add(BellumItemIds.NETHERITE_DAGGER)
        ;
        builder(BellumTags.KUNAIS)
                .add(BellumItemIds.WOODEN_KUNAI)
                .add(BellumItemIds.STONE_KUNAI)
                .add(BellumItemIds.COPPER_KUNAI)
                .add(BellumItemIds.IRON_KUNAI)
                .add(BellumItemIds.GOLDEN_KUNAI)
                .add(BellumItemIds.DIAMOND_KUNAI)
                .add(BellumItemIds.NETHERITE_KUNAI)
        ;

        builder(BellumTags.BATTLE_AXE)
                .add(BellumItemIds.WOODEN_BATTLE_AXE)
                .add(BellumItemIds.STONE_BATTLE_AXE)
                .add(BellumItemIds.COPPER_BATTLE_AXE)
                .add(BellumItemIds.IRON_BATTLE_AXE)
                .add(BellumItemIds.GOLDEN_BATTLE_AXE)
                .add(BellumItemIds.DIAMOND_BATTLE_AXE)
                .add(BellumItemIds.NETHERITE_BATTLE_AXE)
        ;

        builder(BellumTags.LONGSWORDS)
                .add(BellumItemIds.WOODEN_LONGSWORD)
                .add(BellumItemIds.STONE_LONGSWORD)
                .add(BellumItemIds.COPPER_LONGSWORD)
                .add(BellumItemIds.IRON_LONGSWORD)
                .add(BellumItemIds.GOLDEN_LONGSWORD)
                .add(BellumItemIds.DIAMOND_LONGSWORD)
                .add(BellumItemIds.NETHERITE_LONGSWORD)
        ;

        builder(BellumTags.SCRIBE)
                .add(BellumItemIds.COPPER_SCRIBE)
                .add(BellumItemIds.IRON_SCRIBE)
                .add(BellumItemIds.GOLDEN_SCRIBE)
                .add(BellumItemIds.NETHERITE_SCRIBE)
        ;

        builder(ItemTags.TRIDENT_ENCHANTABLE)
                .add(BellumItemIds.HELLFORK)
                .add(BellumItemIds.PITCHFORK)
        ;

        builder(ItemTags.SWEEPING_ENCHANTABLE)
                .addTag(BellumTags.SICKLES)
                .addTag(BellumTags.DAGGERS)
                .addTag(BellumTags.SCYTHES)
                .addTag(BellumTags.BATTLE_AXE)
                .addTag(BellumTags.LONGSWORDS)
                .add(BellumItemIds.ANCHOR)
        ;
        builder(ItemTags.SHARP_WEAPON_ENCHANTABLE)
                .addTag(BellumTags.SICKLES)
                .addTag(BellumTags.DAGGERS)
                .addTag(BellumTags.SCYTHES)
                .addTag(BellumTags.LONGSWORDS)
                .addTag(BellumTags.BATTLE_AXE)
        ;
        builder(ItemTags.DURABILITY_ENCHANTABLE)
                .addTag(BellumTags.SICKLES)
                .addTag(BellumTags.DAGGERS)
                .addTag(BellumTags.SCYTHES)
                .addTag(BellumTags.LONGSWORDS)
                .addTag(BellumTags.BATTLE_AXE)
                .addTag(BellumTags.SCRIBE)
                .add(BellumItemIds.ANCHOR)
        ;
        builder(ItemTags.MINING_ENCHANTABLE)
                .addTag(BellumTags.BATTLE_AXE)
                .addTag(BellumTags.SCYTHES)
                .addTag(BellumTags.SCRIBE)
                .add(BellumItemIds.ANCHOR)
        ;
        builder(ItemTags.MINING_LOOT_ENCHANTABLE)
                .addTag(BellumTags.BATTLE_AXE)
                .addTag(BellumTags.SCYTHES)
                .addTag(BellumTags.SCRIBE)
                .add(BellumItemIds.ANCHOR)
        ;
        builder(ItemTags.FIRE_ASPECT_ENCHANTABLE)
                .addTag(BellumTags.SICKLES)
                .addTag(BellumTags.DAGGERS)
                .addTag(BellumTags.SCYTHES)
                .addTag(BellumTags.BATTLE_AXE)
                .add(BellumItemIds.ANCHOR)
        ;
        builder(ItemTags.MELEE_WEAPON_ENCHANTABLE)
                .addTag(BellumTags.SICKLES)
                .addTag(BellumTags.DAGGERS)
                .addTag(BellumTags.SCYTHES)
                .addTag(BellumTags.LONGSWORDS)
                .addTag(BellumTags.BATTLE_AXE)
        ;
        builder(ItemTags.WEAPON_ENCHANTABLE)
                .addTag(BellumTags.SICKLES)
                .addTag(BellumTags.DAGGERS)
                .addTag(BellumTags.SCYTHES)
                .addTag(BellumTags.LONGSWORDS)
                .addTag(BellumTags.BATTLE_AXE)
        ;
        builder(BellumTags.SHIELD_ENCHANTABLE)
                .add(ItemIds.SHIELD)
        ;
        builder(BellumTags.ATTUNING_DROPPING_WEAPON)
                .add(ItemIds.TRIDENT)
        ;
        builder(BellumTags.REELING_ENCHANTABLE)
                .add(BellumItemIds.ANCHOR)
        ;
        builder(BellumTags.SHOCKWAVE_ENCHANTABLE)
                .add(BellumItemIds.ANCHOR)
        ;
        builder(BellumTags.SHOCKWAVE_DROPPING_WEAPON)
                .add(BellumItemIds.ANCHOR)
        ;

        builder(ItemTags.VANISHING_ENCHANTABLE)
                .addTag(BellumTags.SICKLES)
                .addTag(BellumTags.DAGGERS)
                .addTag(BellumTags.SCYTHES)
                .addTag(BellumTags.BATTLE_AXE)
                .addTag(BellumTags.LONGSWORDS)
                .addTag(BellumTags.SCRIBE)
                .add(BellumItemIds.ANCHOR)
        ;
        builder(BellumTags.REAPING_ENCHANTABLE)
                .addTag(BellumTags.SICKLES)
                .addTag(BellumTags.SCYTHES)
                .add(BellumItemIds.ANCHOR)
        ;
        builder(ItemTags.PIGLIN_LOVED)
                .add(BellumItemIds.GOLDEN_BATTLE_AXE)
                .add(BellumItemIds.GOLDEN_DAGGER)
                .add(BellumItemIds.GOLDEN_SICKLE)
                .add(BellumItemIds.GOLDEN_SCYTHE)
                .add(BellumItemIds.GOLDEN_KUNAI)
                .add(BellumItemIds.GOLDEN_LONGSWORD)
                .add(BellumItemIds.GOLDEN_SCRIBE)
        ;

        builder(BellumTags.DASH_ENCHANTABLE).addTag(BellumTags.LONGSWORDS);
    }
}
