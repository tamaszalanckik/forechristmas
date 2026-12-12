package com.forechristmas.Item;

import com.forechristmas.Forechristmas;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

public class ModItemIds {
    public static ResourceKey<Item> create(String name) {
        return  ResourceKey.create(Registries.ITEM, Forechristmas.id(name));
    }

    public static final ResourceKey<Item> GINGERBREAD_FLAT_UNCOOKED = create("gingerbread_flat_uncooked");

    public static final ResourceKey<Item> GINGERBREAD_FLAT_COOKED = create("gingerbread_flat_cooked");

    public static final ResourceKey<Item> GINGERBREAD_MAN_UNCOOKED = create("gingerbread_man_uncooked");

    public static final ResourceKey<Item> GINGERBREAD_MAN_COOKED = create("gingerbread_man_cooked");

    public static final ResourceKey<Item> GINGERBREAD_STAR_UNCOOKED = create("gingerbread_star_uncooked");

    public static final ResourceKey<Item> GINGERBREAD_STAR_COOKED = create("gingerbread_star_cooked");

    public static final ResourceKey<Item> FLOUR = create("flour");

    public static final ResourceKey<Item> PESTLE = create("pestle");
}