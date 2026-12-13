package com.forechristmas.BlockEntity;

import com.forechristmas.Container.ImplementedContainer;

import net.minecraft.core.BlockPos;
import net.minecraft.core.NonNullList;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.BlockHitResult;

public class MortarBlockEntity extends BlockEntity implements ImplementedContainer {
    private final NonNullList<ItemStack> items = NonNullList.withSize(1, ItemStack.EMPTY);

    public MortarBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.MORTAR_BLOCK_ENTITY, pos, state);
    }

    @Override
    public NonNullList<ItemStack> getItems() {
        return this.items;
    }

    @Override
    public InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        throw new UnsupportedOperationException("Unimplemented method 'useWithoutItem'");
    }

    @Override
    protected void loadAdditional(ValueInput input){
        super.loadAdditional(input);
        ContainerHelper.loadAllItems(input, this.items);
    }

    @Override 
    protected void saveAdditional(ValueOutput output){
        ContainerHelper.saveAllItems(output, this.items);
        super.saveAdditional(output);
    }
}
