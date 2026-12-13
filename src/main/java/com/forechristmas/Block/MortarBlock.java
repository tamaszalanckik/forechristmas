package com.forechristmas.Block;

import org.jspecify.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.level.Level;

import com.forechristmas.BlockEntity.MortarBlockEntity;

public class MortarBlock extends BaseEntityBlock {
    public MortarBlock(Properties settings) {
        super(settings);
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new MortarBlockEntity(pos, state);
    }

    @Override
    protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level world, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit){
        if(!(world.getBlockEntity(pos) instanceof MortarBlockEntity mortarBlockEntity)){
            return InteractionResult.PASS;
        }

        if(!player.getItemInHand(hand).isEmpty() && mortarBlockEntity.isEmpty()){
            mortarBlockEntity.setItem(0, player.getItemInHand(hand).copy());
            player.getItemInHand(hand).setCount(0);
        }

        return InteractionResult.SUCCESS;
    }
}
