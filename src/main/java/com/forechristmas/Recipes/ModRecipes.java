package com.forechristmas.Recipes;

import com.forechristmas.Forechristmas;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;

public class ModRecipes {
    public static void initialize() { }

    public static final RecipeSerializer<MillstoneRecipe> MILLSTONE_RECIPE_SERIALIZER = Registry.register(
            BuiltInRegistries.RECIPE_SERIALIZER,
            Identifier.fromNamespaceAndPath("forechristmas", "millstone"),
            new RecipeSerializer<>(MillstoneRecipe.CODEC, MillstoneRecipe.STREAM_CODEC)
    );

    public static final RecipeType<MillstoneRecipe> MILLSTONE_RECIPE_TYPE = Registry.register(
            BuiltInRegistries.RECIPE_TYPE,
            Identifier.fromNamespaceAndPath("forechristmas", "millstone"),
            new RecipeType<MillstoneRecipe>() {
                @Override
                public String toString() {
                    return "forechristmas:millstone";
                }
            }
    );
}
