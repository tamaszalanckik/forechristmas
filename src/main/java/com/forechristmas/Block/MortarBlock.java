package com.forechristmas.Block;

import org.jspecify.annotations.Nullable;

import com.forechristmas.BlockEntity.MortarBlockEntity;
import com.forechristmas.Item.ModItems;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;

public class MortarBlock extends BaseEntityBlock {
    public static final IntegerProperty MORTAR_FULLNESS = IntegerProperty.create("mortar_fullness", 0, 3);

    public MortarBlock(Properties settings) {
        super(settings);
        
        registerDefaultState(defaultBlockState().setValue(MORTAR_FULLNESS, 0));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder){
        builder.add(MORTAR_FULLNESS);
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new MortarBlockEntity(pos, state);
    }

    @Override
    protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit){
        if(!(level.getBlockEntity(pos) instanceof MortarBlockEntity mortarBlockEntity)){
            return InteractionResult.PASS;
        }

        ItemStack blockStack = mortarBlockEntity.getItem(0);
        ItemStack playerStack = player.getItemInHand(hand);

        if(blockStack.getCount() < 3 && playerStack.is(Items.WHEAT)){

            mortarBlockEntity.setItem(0, blockStack.isEmpty() ? playerStack.copyWithCount(1) : playerStack.copyWithCount(blockStack.getCount() + 1));
            playerStack.setCount(playerStack.getCount() - 1);

            int blockState = state.getValue(MORTAR_FULLNESS);
            level.setBlockAndUpdate(pos, state.setValue(MORTAR_FULLNESS, blockState + 1));

            return InteractionResult.SUCCESS;
        }

        if (player.getItemInHand(hand).is(ModItems.PESTLE)){
            int count = blockStack.getCount();
            ItemStack itemStack = new ItemStack(ModItems.FLOUR, count * 2);

            popResourceFromFace(level, pos, Direction.UP, itemStack);

            mortarBlockEntity.setItem(0, ItemStack.EMPTY);
            level.setBlockAndUpdate(pos, state.setValue(MORTAR_FULLNESS, 0));
        }
        
        return InteractionResult.PASS;
    }
}
