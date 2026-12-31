package net.enderboy500.bellum.content;

import net.enderboy500.bellum.Bellum;
import net.enderboy500.bellum.recipe.KunaiTippingRecipe;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.crafting.RecipeSerializer;

public class BellumRecipes {
    public static final RecipeSerializer<KunaiTippingRecipe> KUNAI_TIPPING = Registry.register(
            BuiltInRegistries.RECIPE_SERIALIZER,
            Bellum.id("kunai_tipping"),
            new RecipeSerializer<>(KunaiTippingRecipe.MAP_CODEC, KunaiTippingRecipe.STREAM_CODEC)
    );

    public static void load() {

    }
}
