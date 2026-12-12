package com.forechristmas;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTabs;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.forechristmas.Block.ModBlocks;
import com.forechristmas.BlockEntity.ModBlockEntities;
import com.forechristmas.Item.ModItems;

public class Forechristmas implements ModInitializer {
	public static final String MOD_ID = "forechristmas";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModItems.initialize();
		ModBlocks.initialize();
		ModBlockEntities.initialize();

		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FOOD_AND_DRINKS).register((c) -> c.accept(ModItems.GINGERBREAD_FLAT_UNCOOKED));
		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FOOD_AND_DRINKS).register((c) -> c.accept(ModItems.GINGERBREAD_FLAT_COOKED));
		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FOOD_AND_DRINKS).register((c) -> c.accept(ModItems.GINGERBREAD_MAN_UNCOOKED));
		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FOOD_AND_DRINKS).register((c) -> c.accept(ModItems.GINGERBREAD_MAN_COOKED));
		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FOOD_AND_DRINKS).register((c) -> c.accept(ModItems.GINGERBREAD_STAR_UNCOOKED));
		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FOOD_AND_DRINKS).register((c) -> c.accept(ModItems.GINGERBREAD_STAR_COOKED));
		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FOOD_AND_DRINKS).register((c) -> c.accept(ModItems.FLOUR));
		
		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FUNCTIONAL_BLOCKS).register((c) -> c.accept(ModBlocks.MILLSTONE.asItem()));
		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FUNCTIONAL_BLOCKS).register((c) -> c.accept(ModBlocks.MORTAR.asItem()));

		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register((c) -> c.accept(ModItems.PESTLE));
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
