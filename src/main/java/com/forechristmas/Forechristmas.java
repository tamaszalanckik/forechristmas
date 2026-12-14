package com.forechristmas;

import com.forechristmas.Recipes.ModRecipes;
import com.forechristmas.Types.ModMenuTypes;
import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;

import com.forechristmas.Block.ModBlocks;
import com.forechristmas.BlockEntity.ModBlockEntities;
import com.forechristmas.Item.ModItems;

public class Forechristmas implements ModInitializer {
	public static final String MOD_ID = "forechristmas";

	@Override
	public void onInitialize() {
		ModItems.initialize();
		ModItems.accept();

		ModBlocks.initialize();
		ModBlocks.accept();

		ModBlockEntities.initialize();

		ModMenuTypes.initialize();

		ModRecipes.initialize();
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
