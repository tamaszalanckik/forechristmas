package com.forechristmas.Recipes;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.Nullable;

import java.util.Optional;


public class MillstoneRecipe implements Recipe<SingleRecipeInput> {
    private final Ingredient input;
    private final ItemStackTemplate result;
    private final Optional<ItemStackTemplate> bonusResult;
    private final float bonusChance;

    public MillstoneRecipe(ItemStackTemplate result, Ingredient input, Optional<ItemStackTemplate> bonusResult, float bonusChance) {
        this.input = input;
        this.result = result;
        this.bonusChance = bonusChance;
        this.bonusResult = bonusResult;
    }

    public ItemStackTemplate getResult() {
        return this.result;
    }

    public Ingredient getInput() {
        return this.input;
    }

    public Optional<ItemStackTemplate> getBonusResult() {
        return this.bonusResult;
    }

    public float getBonusChance() {
        return this.bonusChance;
    }

    public ItemStack rollBonus(RandomSource random) {
        if (this.bonusResult.isPresent() && random.nextFloat() < this.bonusChance) { return this.bonusResult.get().create(); }
        return ItemStack.EMPTY;
    }

    @Override
    public boolean matches(SingleRecipeInput input, Level level) {
        return this.input.test(input.item());
    }

    @Override
    public ItemStack assemble(SingleRecipeInput input) {
        return this.result.create();
    }

    @Override
    public RecipeSerializer<? extends Recipe<SingleRecipeInput>> getSerializer() {
        return ModRecipes.MILLSTONE_RECIPE_SERIALIZER;
    }

    @Override
    public RecipeType<? extends Recipe<SingleRecipeInput>> getType() {
        return ModRecipes.MILLSTONE_RECIPE_TYPE;
    }

    public static final MapCodec<MillstoneRecipe> CODEC = RecordCodecBuilder.mapCodec(instance ->
            instance.group(
                    ItemStackTemplate.CODEC.fieldOf("result").forGetter(MillstoneRecipe::getResult),
                    Ingredient.CODEC.fieldOf("input").forGetter(MillstoneRecipe::getInput),
                    ItemStackTemplate.CODEC.optionalFieldOf("bonus_result").forGetter(MillstoneRecipe::getBonusResult),
                    Codec.FLOAT.optionalFieldOf("bonus_chance", 0.0f).forGetter(MillstoneRecipe::getBonusChance)
            ).apply(instance, MillstoneRecipe::new)
    );

    public static final StreamCodec<RegistryFriendlyByteBuf, MillstoneRecipe> STREAM_CODEC = StreamCodec.composite(
            ItemStackTemplate.STREAM_CODEC,
            MillstoneRecipe::getResult,
            Ingredient.CONTENTS_STREAM_CODEC,
            MillstoneRecipe::getInput,
            ByteBufCodecs.optional(ItemStackTemplate.STREAM_CODEC),
            MillstoneRecipe::getBonusResult,
            ByteBufCodecs.FLOAT,
            MillstoneRecipe::getBonusChance,
            MillstoneRecipe::new
    );

    @Override
    public @Nullable RecipeBookCategory recipeBookCategory() {
        return null;
    }

    @Override
    public PlacementInfo placementInfo() {
        return PlacementInfo.NOT_PLACEABLE;
    }

    @Override
    public boolean isSpecial() {
        return true;
    }

    @Override
    public boolean showNotification() {
        return true;
    }

    @Override
    public String group() {
        return "upgrading";
    }
}
