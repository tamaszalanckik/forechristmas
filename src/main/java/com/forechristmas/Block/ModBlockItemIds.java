package com.forechristmas.Block;

import com.forechristmas.Forechristmas;

import net.minecraft.references.BlockItemId;
import net.minecraft.resources.Identifier;

public class ModBlockItemIds {
    private static BlockItemId create(String name) {
        Identifier id = Forechristmas.id(name);
        return BlockItemId.create(id, id);
    }

    public static final BlockItemId MILLSTONE = create("millstone");

    public static final BlockItemId MORTAR = create("mortar");
}
