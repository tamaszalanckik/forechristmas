package com.forechristmas.Item;

import java.util.function.Function;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;

public class ModItems {
    private static final FoodProperties COOKED = new FoodProperties.Builder().nutrition(5).build();
    private static final FoodProperties UNCOOKED = new FoodProperties.Builder().nutrition(3).build();

    public static void initialize () {}

    public static Item register(ResourceKey<Item> itemKey, Function<Item.Properties, Item> itemFactory, Item.Properties settings) {
        Item item = itemFactory.apply(settings.setId(itemKey));

        Registry.register(BuiltInRegistries.ITEM, itemKey, item);

        return item;
    }

    public static final Item GINGERBREAD_FLAT_UNCOOKED = register(
        ModItemIds.GINGERBREAD_FLAT_UNCOOKED,
        Item::new,
        new Item.Properties().food(UNCOOKED)
    );

    public static final Item GINGERBREAD_FLAT_COOKED = register(
        ModItemIds.GINGERBREAD_FLAT_COOKED,
        Item::new,
        new Item.Properties().food(COOKED)
    );

    public static final Item GINGERBREAD_MAN_UNCOOKED = register(
        ModItemIds.GINGERBREAD_MAN_UNCOOKED,
        Item::new,
        new Item.Properties().food(UNCOOKED)
    );

    public static final Item GINGERBREAD_MAN_COOKED = register(
        ModItemIds.GINGERBREAD_MAN_COOKED,
        Item::new,
        new Item.Properties().food(COOKED)
    );

    public static final Item GINGERBREAD_STAR_UNCOOKED = register(
        ModItemIds.GINGERBREAD_STAR_UNCOOKED,
        Item::new,
        new Item.Properties().food(UNCOOKED)
    );

    public static final Item GINGERBREAD_STAR_COOKED = register(
        ModItemIds.GINGERBREAD_STAR_COOKED,
        Item::new,
        new Item.Properties().food(COOKED)
    );

    public static final Item FLOUR = register(
        ModItemIds.FLOUR,
        Item::new,
        new Item.Properties()
    );

    public static final Item PESTLE = register(
        ModItemIds.PESTLE,
        Item::new,
        new Item.Properties()
    );
}
