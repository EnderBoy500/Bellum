package net.enderboy500.bellum.data.generators;

import net.enderboy500.enderlib.data.ERecipeGenerator;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;

public abstract class AbstractBellumRecipeGenerator extends ERecipeGenerator {
    public AbstractBellumRecipeGenerator(HolderLookup.Provider registries, RecipeOutput recipeOutput) {
        super(registries, recipeOutput);
    }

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

    public void generateNaginata(ItemLike base, Item outputItem) {
        this.shaped(RecipeCategory.COMBAT, outputItem).define('#', base).define('/', Items.STICK).pattern("  #")
                .pattern(" / ").pattern("/  ").unlockedBy(getHasName(outputItem), has(base)).save(output);
    }
}
