package net.enderboy500.bellum.data.providers;

import net.enderboy500.bellum.Bellum;
import net.enderboy500.bellum.content.BellumItems;
import net.enderboy500.bellum.util.BellumTags;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricAdvancementProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementType;
import net.minecraft.advancements.predicates.ItemPredicate;
import net.minecraft.advancements.triggers.InventoryChangeTrigger;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;

import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

public class BellumAdvancementProvider extends FabricAdvancementProvider {
    public BellumAdvancementProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(output, registryLookup);
    }

    @Override
    public void generateAdvancement(HolderLookup.Provider registryLookup, Consumer<AdvancementHolder> consumer) {
        HolderGetter<Item> itemRegistryEntryLookup = registryLookup.lookupOrThrow(Registries.ITEM);

        AdvancementHolder bellum = Advancement.Builder.advancement()
                .parent(createPlaceholder(Identifier.withDefaultNamespace("adventure/root")))
                .display(
                        BellumItems.IRON_SICKLE,
                        Component.translatable("advancement.bellum.bellum.title"),
                        Component.translatable("advancement.bellum.bellum.desc"),
                        AdvancementType.TASK,
                        true,
                        true,
                        false
                ).addCriterion("got_bellum_item", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(itemRegistryEntryLookup, BellumTags.BELLUM_ITEMS)))
                .save(consumer, Bellum.id("get_bellum_item"));

        AdvancementHolder popSickle = Advancement.Builder.advancement()
                .parent(bellum)
                .display(
                        BellumItems.GOLDEN_SICKLE,
                        Component.translatable("advancement.bellum.pop_sickle.title"),
                        Component.translatable("advancement.bellum.pop_sickle.desc"),
                        AdvancementType.TASK,
                        true,
                        true,
                        false
                ).addCriterion("got_sickle", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(itemRegistryEntryLookup, BellumTags.SICKLES)))
                .save(consumer, Bellum.id("pop_sickle"));

        AdvancementHolder canI = Advancement.Builder.advancement()
                .parent(bellum)
                .display(
                        BellumItems.IRON_KUNAI,
                        Component.translatable("advancement.bellum.can_i.title"),
                        Component.translatable("advancement.bellum.can_i.desc"),
                        AdvancementType.TASK,
                        true,
                        true,
                        false
                ).addCriterion("got_kunai", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(itemRegistryEntryLookup, BellumTags.KUNAIS)))
                .save(consumer, Bellum.id("get_kunai"));

        AdvancementHolder reallySwordOnAStick = Advancement.Builder.advancement()
                .parent(bellum)
                .display(
                        BellumItems.IRON_NAGINATA,
                        Component.translatable("advancement.bellum.really_sword_on_a_stick.title"),
                        Component.translatable("advancement.bellum.really_sword_on_a_stick.desc"),
                        AdvancementType.TASK,
                        true,
                        true,
                        false
                ).addCriterion("got_naginata", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(itemRegistryEntryLookup, BellumTags.NAGINATA)))
                .save(consumer, Bellum.id("get_naginata"));

        AdvancementHolder aFieryUpgrade = Advancement.Builder.advancement()
                .parent(bellum)
                .display(
                        BellumItems.HELLFORK,
                        Component.translatable("advancement.bellum.a_fiery_upgrade.title"),
                        Component.translatable("advancement.bellum.a_fiery_upgrade.desc"),
                        AdvancementType.TASK,
                        true,
                        true,
                        false
                ).addCriterion("upgraded_trident", InventoryChangeTrigger.TriggerInstance.hasItems(BellumItems.HELLFORK))
                .save(consumer, Bellum.id("updgraded_trident"));

        AdvancementHolder subScribe = Advancement.Builder.advancement()
                .parent(bellum)
                .display(
                        BellumItems.IRON_SCRIBE,
                        Component.translatable("advancement.bellum.sub_scribe.title"),
                        Component.translatable("advancement.bellum.sub_scribe.desc"),
                        AdvancementType.TASK,
                        true,
                        true,
                        false
                ).addCriterion("got_scribe", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(itemRegistryEntryLookup, BellumTags.SCRIBE)))
                .save(consumer, Bellum.id("get_scribe"));

        /*AdvancementHolder goggleCom = Advancement.Builder.advancement()
                .parent(bellum)
                .display(
                        BellumExperimentalContent.GOGGLES,
                        Component.translatable("advancement.bellum.goggle_com.title"),
                        Component.translatable("advancement.bellum.goggle_com.desc"),
                        null,
                        AdvancementType.TASK,
                        true,
                        true,
                        false
                ).addCriterion("got_goggles", InventoryChangeTrigger.TriggerInstance.hasItems(BellumExperimentalContent.GOGGLES))
                .save(consumer, Bellum.MOD_ID + ":get_goggles");

        AdvancementHolder lensCollector = Advancement.Builder.advancement()
                .parent(goggleCom)
                .display(
                        BellumExperimentalContent.TRUE_SIGHT_LENS,
                        Component.translatable("advancement.bellum.lens_collector.title"),
                        Component.translatable("advancement.bellum.lens_collector.desc"),
                        null,
                        AdvancementType.GOAL,
                        true,
                        true,
                        false
                ).addCriterion("got_lenses", InventoryChangeTrigger.TriggerInstance.hasItems(BellumExperimentalContent.TRUE_SIGHT_LENS, BellumExperimentalContent.RECONNAISSANCE_LENS,
                        BellumExperimentalContent.SPECTRAL_LENS, BellumExperimentalContent.TRACKING_LENS))
                .save(consumer, Bellum.MOD_ID + ":got_lenses");*/
    }
}
