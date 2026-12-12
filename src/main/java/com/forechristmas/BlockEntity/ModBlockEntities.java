package com.forechristmas.BlockEntity;

import com.forechristmas.Forechristmas;
import com.forechristmas.Block.ModBlocks;

import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;

public class ModBlockEntities {
    public static void initialize() {}

    public static final BlockEntityType<MortarBlockEntity> MORTAR_BLOCK_ENTITY = 
        register("mortar", MortarBlockEntity::new, ModBlocks.MORTAR);

    public static final BlockEntityType<MillstoneBlockEntity> MILLSTONE_BLOCK_ENTITY =
            register("millstone", MillstoneBlockEntity::new, ModBlocks.MILLSTONE);

    private static <T extends BlockEntity> BlockEntityType<T> register(
            String name,
            FabricBlockEntityTypeBuilder.Factory<? extends T> entityFactory,
            Block... blocks
    ) {
        Identifier id = Forechristmas.id(name);
        return Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, id, FabricBlockEntityTypeBuilder.<T>create(entityFactory, blocks).build());
    }
}
