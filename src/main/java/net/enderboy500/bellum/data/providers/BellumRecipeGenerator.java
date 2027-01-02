package net.enderboy500.bellum.data.providers;

import net.enderboy500.bellum.content.BellumItems;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.SmithingTransformRecipeBuilder;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.ItemLike;

import java.util.concurrent.CompletableFuture;

public class BellumRecipeGenerator extends FabricRecipeProvider {
    public BellumRecipeGenerator(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, BootstrapContext<Recipe<?>> recipes, BootstrapContext<Advancement> advancements) {
        return new RecipeProvider(recipes, advancements) {
            public void generateScribe(ItemLike base, Item outputItem) {
                this.shaped(RecipeCategory.TOOLS, outputItem).define('#', base).define('/', Items.AMETHYST_SHARD).pattern(" /").pattern("# ")
                        .unlockedBy(getHasName(outputItem), has(base)).save(output);
            }

            public void generateDagger(ItemLike base, Item outputItem) {
                this.shaped(RecipeCategory.COMBAT, outputItem).define('#', base).define('/', Items.STICK).pattern("#").pattern("/")
                        .unlockedBy(getHasName(outputItem), has(base)).save(output);
            }

            public void generateSickle(ItemLike base, Item outputItem) {
                this.shaped(RecipeCategory.COMBAT, outputItem).define('#', base).define('/', Items.STICK).pattern(" # ").pattern("  #").pattern("/# ")
                        .unlockedBy(getHasName(outputItem), has(base)).save(output);
            }

            public void generateScythe(ItemLike base, ItemLike hoe, Item outputItem) {
                this.shaped(RecipeCategory.COMBAT, outputItem).define('#', base).define('|', hoe).define('/', Items.STICK).pattern("## ").pattern(" |#").pattern("/  ")
                        .unlockedBy(getHasName(outputItem), has(base)).save(output);
            }

            public void generateBattleAxe(Item outputItem,ItemLike base) {
                this.shaped(RecipeCategory.COMBAT, outputItem).define('#', base).define('/', Items.STICK).pattern("###").pattern("#/#").pattern(" / ")
                        .unlockedBy(getHasName(outputItem), has(base)).save(output);
            }

            public void generateKunai(ItemLike base, Item outputItem) {
                this.shaped(RecipeCategory.COMBAT, outputItem, 2).define('#', base).define('/', Items.STICK).pattern("#")
                        .pattern("/").pattern("#").unlockedBy(getHasName(outputItem), has(base)).save(output);
            }

            public void generateLongsword(ItemLike sword, ItemLike base, Item outputItem) {
                this.shaped(RecipeCategory.COMBAT, outputItem).define('#', base).define('S', sword)
                        .pattern("  #").pattern("## ").pattern("S# ").unlockedBy(getHasName(outputItem), has(sword)).save(output);
            }

            @Override
            public void buildRecipes() {
                this.shaped(RecipeCategory.COMBAT, BellumItems.WOODEN_SICKLE).define('#', ItemTags.PLANKS).define('/', Items.STICK).pattern(" # ").pattern("  #").pattern("/# ")
                        .unlockedBy(getHasName(BellumItems.WOODEN_SICKLE), has(ItemTags.PLANKS)).save(output);
                this.shaped(RecipeCategory.COMBAT, BellumItems.STONE_SICKLE).define('#', ItemTags.STONE_CRAFTING_MATERIALS).define('/', Items.STICK).pattern(" # ").pattern("  #").pattern("/# ")
                        .unlockedBy(getHasName(BellumItems.STONE_SICKLE), has(ItemTags.STONE_CRAFTING_MATERIALS)).save(output);
                generateSickle(Items.COPPER_INGOT, BellumItems.COPPER_SICKLE);
                generateSickle(Items.IRON_INGOT, BellumItems.IRON_SICKLE);
                generateSickle(Items.GOLD_INGOT, BellumItems.GOLDEN_SICKLE);
                generateSickle(Items.DIAMOND, BellumItems.DIAMOND_SICKLE);

                this.shaped(RecipeCategory.COMBAT, BellumItems.WOODEN_SCYTHE).define('#', ItemTags.PLANKS).define('|', Items.WOODEN_HOE).define('/', Items.STICK).pattern("## ").pattern(" |#").pattern("/  ")
                        .unlockedBy(getHasName(BellumItems.WOODEN_SCYTHE), has(ItemTags.PLANKS)).save(output);
                this.shaped(RecipeCategory.COMBAT, BellumItems.STONE_SCYTHE).define('#', ItemTags.STONE_CRAFTING_MATERIALS).define('|', Items.STONE_HOE).define('/', Items.STICK).pattern("## ").pattern(" |#").pattern("/  ")
                        .unlockedBy(getHasName(BellumItems.STONE_SCYTHE), has(ItemTags.STONE_CRAFTING_MATERIALS)).save(output);
                generateScythe(Items.COPPER_INGOT, Items.COPPER_HOE, BellumItems.COPPER_SCYTHE);
                generateScythe(Items.IRON_INGOT, Items.IRON_HOE, BellumItems.IRON_SCYTHE);
                generateScythe(Items.GOLD_INGOT, Items.GOLDEN_HOE, BellumItems.GOLDEN_SCYTHE);
                generateScythe(Items.DIAMOND, Items.DIAMOND_HOE, BellumItems.DIAMOND_SCYTHE);

                this.shaped(RecipeCategory.COMBAT, BellumItems.WOODEN_DAGGER).define('#', ItemTags.PLANKS).define('/', Items.STICK).pattern("#").pattern("/")
                        .unlockedBy(getHasName(BellumItems.WOODEN_DAGGER), has(ItemTags.PLANKS)).save(output);
                this.shaped(RecipeCategory.COMBAT, BellumItems.STONE_DAGGER).define('#', ItemTags.STONE_CRAFTING_MATERIALS).define('/', Items.STICK).pattern("#").pattern("/")
                        .unlockedBy(getHasName(BellumItems.STONE_DAGGER), has(ItemTags.STONE_CRAFTING_MATERIALS)).save(output);
                generateDagger(Items.COPPER_INGOT, BellumItems.COPPER_DAGGER);
                generateDagger(Items.IRON_INGOT, BellumItems.IRON_DAGGER);
                generateDagger(Items.GOLD_INGOT, BellumItems.GOLDEN_DAGGER);
                generateDagger(Items.DIAMOND,  BellumItems.DIAMOND_DAGGER);

                this.shaped(RecipeCategory.COMBAT, BellumItems.WOODEN_KUNAI, 2).define('#', ItemTags.PLANKS).define('/', Items.STICK)
                        .pattern("#").pattern("/").pattern("#")
                        .unlockedBy(getHasName(BellumItems.WOODEN_KUNAI), has(ItemTags.PLANKS)).save(output);
                this.shaped(RecipeCategory.COMBAT, BellumItems.STONE_KUNAI, 2).define('#', ItemTags.STONE_CRAFTING_MATERIALS)
                        .define('/', Items.STICK).pattern("#").pattern("/").pattern("#")
                        .unlockedBy(getHasName(BellumItems.STONE_KUNAI), has(ItemTags.STONE_CRAFTING_MATERIALS)).save(output);
                generateKunai(Items.COPPER_INGOT, BellumItems.COPPER_KUNAI);
                generateKunai(Items.IRON_INGOT, BellumItems.IRON_KUNAI);
                generateKunai(Items.GOLD_INGOT, BellumItems.GOLDEN_KUNAI);
                generateKunai(Items.DIAMOND, BellumItems.DIAMOND_KUNAI);

                generateBattleAxe(BellumItems.COPPER_BATTLE_AXE, Items.COPPER_INGOT);
                generateBattleAxe(BellumItems.IRON_BATTLE_AXE, Items.IRON_INGOT);
                generateBattleAxe(BellumItems.GOLDEN_BATTLE_AXE, Items.GOLD_INGOT);
                generateBattleAxe(BellumItems.DIAMOND_BATTLE_AXE, Items.DIAMOND);

                this.shaped(RecipeCategory.COMBAT, BellumItems.WOODEN_LONGSWORD).define('#', ItemTags.PLANKS).define('S', Items.WOODEN_SWORD)
                        .pattern("  #").pattern("## ").pattern("S# ").unlockedBy(getHasName(BellumItems.WOODEN_LONGSWORD), has(Items.WOODEN_SWORD)).save(output);
                this.shaped(RecipeCategory.COMBAT, BellumItems.STONE_LONGSWORD).define('#', ItemTags.STONE_TOOL_MATERIALS).define('S', Items.STONE_SWORD)
                        .pattern("  #").pattern("## ").pattern("S# ").unlockedBy(getHasName(BellumItems.STONE_LONGSWORD), has(Items.STONE_SWORD)).save(output);
                generateLongsword(Items.COPPER_SWORD, Items.COPPER_INGOT, BellumItems.COPPER_LONGSWORD);
                generateLongsword(Items.IRON_SWORD, Items.IRON_INGOT, BellumItems.IRON_LONGSWORD);
                generateLongsword(Items.GOLDEN_SWORD, Items.GOLD_INGOT, BellumItems.GOLDEN_LONGSWORD);
                generateLongsword(Items.DIAMOND_SWORD, Items.DIAMOND, BellumItems.DIAMOND_LONGSWORD);

                netheriteSmithing(BellumItems.DIAMOND_LONGSWORD, RecipeCategory.COMBAT, BellumItems.NETHERITE_LONGSWORD);

                this.shaped(RecipeCategory.COMBAT, BellumItems.NETHERITE_KUNAI, 8).define('#', BellumItems.DIAMOND_KUNAI)
                        .define('N', Items.NETHERITE_INGOT).pattern("###").pattern("#N#").pattern("###")
                        .unlockedBy(getHasName(BellumItems.NETHERITE_KUNAI), has(Items.NETHERITE_INGOT)).save(output);

                this.shaped(RecipeCategory.COMBAT, BellumItems.WOODEN_BATTLE_AXE).define('#', ItemTags.PLANKS).define('/', Items.STICK).pattern("###").pattern("#/#").pattern(" / ")
                        .unlockedBy(getHasName(BellumItems.WOODEN_BATTLE_AXE), has(ItemTags.PLANKS)).save(output);
                this.shaped(RecipeCategory.COMBAT, BellumItems.STONE_BATTLE_AXE).define('#', ItemTags.STONE_CRAFTING_MATERIALS).define('/', Items.STICK).pattern("###").pattern("#/#").pattern(" / ")
                        .unlockedBy(getHasName(BellumItems.STONE_BATTLE_AXE), has(ItemTags.STONE_CRAFTING_MATERIALS)).save(output);
                copySmithingTemplate(BellumItems.HELLFORK_UPGRADE_SMITHING_TEMPLATE, Items.NETHERITE_INGOT);

                SmithingTransformRecipeBuilder.smithing(Ingredient.of(BellumItems.HELLFORK_UPGRADE_SMITHING_TEMPLATE), Ingredient.of(Items.TRIDENT), tag(ItemTags.NETHERITE_TOOL_MATERIALS), RecipeCategory.COMBAT, BellumItems.HELLFORK).unlocks("has_netherite_ingot", this.has(ItemTags.NETHERITE_TOOL_MATERIALS)).save(this.output, getItemName(BellumItems.HELLFORK) + "_smithing");

                this.shaped(RecipeCategory.COMBAT, BellumItems.PITCHFORK).define('/', Items.STICK).define('#', Items.IRON_INGOT)
                        .pattern(" ##").pattern(" /#").pattern("/  ").unlockedBy(getHasName(BellumItems.PITCHFORK), has(Items.IRON_INGOT)).save(output);

                generateScribe(Items.IRON_INGOT, BellumItems.IRON_SCRIBE);
                generateScribe(Items.COPPER_INGOT, BellumItems.COPPER_SCRIBE);
                generateScribe(Items.GOLD_INGOT, BellumItems.GOLDEN_SCRIBE);
                generateScribe(Items.NETHERITE_INGOT, BellumItems.NETHERITE_SCRIBE);
            }
        };
    }
}
