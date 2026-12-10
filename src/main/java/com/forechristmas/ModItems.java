package com.forechristmas;

import java.util.function.Function;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;

public class ModItems {
    public static void initialize () {}

    public static Item register(ResourceKey<Item> itemKey, Function<Item.Properties, Item> itemFactory, Item.Properties settings) {
        Item item = itemFactory.apply(settings.setId(itemKey));

        Registry.register(BuiltInRegistries.ITEM, itemKey, item);

        return item;
    }

    public static final Item GINGERBREAD_FLAT_UNCOOKED = register(
        ModItemIds.GINGERBREAD_FLAT_UNCOOKED,
        Item::new,
        new Item.Properties().food(new FoodProperties.Builder().nutrition(2).build())
    );

    public static final Item GINGERBREAD_FLAT_COOKED = register(
        ModItemIds.GINGERBREAD_FLAT_COOKED,
        Item::new,
        new Item.Properties().food(new FoodProperties.Builder().nutrition(5).build())
    );

    public static final Item GINGERBREAD_MAN_UNCOOKED = register(
        ModItemIds.GINGERBREAD_MAN_UNCOOKED,
        Item::new,
        new Item.Properties().food(new FoodProperties.Builder().nutrition(2).build())
    );

    public static final Item GINGERBREAD_MAN_COOKED = register(
        ModItemIds.GINGERBREAD_MAN_COOKED,
        Item::new,
        new Item.Properties().food(new FoodProperties.Builder().nutrition(5).build())
    );

    public static final Item GINGERBREAD_STAR_UNCOOKED = register(
        ModItemIds.GINGERBREAD_STAR_UNCOOKED,
        Item::new,
        new Item.Properties().food(new FoodProperties.Builder().nutrition(2).build())
    );

    public static final Item GINGERBREAD_STAR_COOKED = register(
        ModItemIds.GINGERBREAD_STAR_COOKED,
        Item::new,
        new Item.Properties().food(new FoodProperties.Builder().nutrition(5).build())
    );
}
