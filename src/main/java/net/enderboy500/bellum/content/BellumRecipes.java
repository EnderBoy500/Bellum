package net.enderboy500.bellum.content;

import net.enderboy500.bellum.Bellum;
import net.enderboy500.bellum.recipe.KunaiTippingRecipe;
import net.enderboy500.enderlib.registry.template.EUnvariedRegistry;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;

public class BellumRecipes {
    static EUnvariedRegistry registry = new EUnvariedRegistry(Bellum.MOD_ID);
    public static final RecipeSerializer<KunaiTippingRecipe> KUNAI_TIPPING = (RecipeSerializer<KunaiTippingRecipe>) registry.registerRecipeSerializer("kunai_tipping", new CustomRecipe.Serializer<>(KunaiTippingRecipe::new));

    public static void loadRecipes() {}
}
