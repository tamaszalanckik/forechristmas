package com.forechristmas.Block;

import org.jspecify.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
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

        ItemStack blockStack = mortarBlockEntity.getItem(0);

        if(blockStack.getCount() < 3 && player.getItemInHand(hand).is(Items.WHEAT)){
            ItemStack playerStack = player.getItemInHand(hand);

            if (blockStack.isEmpty()){
                mortarBlockEntity.setItem(0, playerStack.copyWithCount(1));
            }
            else {
                mortarBlockEntity.setItem(0, playerStack.copyWithCount(blockStack.getCount() + 1));
            }

            playerStack.setCount(playerStack.getCount() - 1);

            return InteractionResult.SUCCESS;
        }
        
        return InteractionResult.PASS;
    }
}
