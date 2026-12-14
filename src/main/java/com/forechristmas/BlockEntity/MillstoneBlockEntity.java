package com.forechristmas.BlockEntity;

import com.forechristmas.Menu.MillstoneMenu;
import com.forechristmas.Recipes.MillstoneRecipe;
import com.forechristmas.Recipes.ModRecipes;
import net.minecraft.core.BlockPos;
import net.minecraft.core.NonNullList;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.Container;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.BlockHitResult;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import com.forechristmas.Container.ImplementedContainer;

import java.util.Optional;

public class MillstoneBlockEntity extends BlockEntity implements ImplementedContainer, MenuProvider {
    private static final int INPUT_SLOT = 0;
    private static final int OUTPUT_SLOT = 1;
    private static final int BONUS_SLOT = 2;

    private final NonNullList<ItemStack> items = NonNullList.withSize(3, ItemStack.EMPTY);
    private final RecipeManager.CachedCheck<SingleRecipeInput, MillstoneRecipe> quickCheck;

    private int progress = 0;
    private final int maxProgress = 100;

    public MillstoneBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.MILLSTONE_BLOCK_ENTITY, pos, state);
        this.quickCheck = RecipeManager.createCheck(ModRecipes.MILLSTONE_RECIPE_TYPE);
    }

    public static void tick(Level level, BlockPos pos, BlockState state, MillstoneBlockEntity entity) {
        if (!(level instanceof ServerLevel serverLevel)) { return; }

        Optional<RecipeHolder<MillstoneRecipe>> recipeHolder = entity.getCurrentRecipe(serverLevel);

        if (recipeHolder.isPresent() && entity.canCraft(recipeHolder.get().value())) {
            entity.progress++;
            setChanged(level, pos, state);

            if (entity.progress >= entity.maxProgress) {
                entity.craftItem(serverLevel, recipeHolder.get().value());
                entity.progress = 0;
            }
        } else {
            if (entity.progress > 0) {
                entity.progress = 0;
                setChanged(level, pos, state);
            }
        }
    }

    private Optional<RecipeHolder<MillstoneRecipe>> getCurrentRecipe(ServerLevel level) {
        ItemStack inputStack = this.items.get(INPUT_SLOT);
        if (inputStack.isEmpty()) {
            return Optional.empty();
        }
        return this.quickCheck.getRecipeFor(new SingleRecipeInput(inputStack), level);
    }

    private boolean canCraft(MillstoneRecipe recipe) {
        ItemStack resultStack = recipe.assemble(new SingleRecipeInput(this.items.get(INPUT_SLOT)));
        if (resultStack.isEmpty()) {
            return false;
        }

        if (!canInsertIntoSlot(OUTPUT_SLOT, resultStack)) {
            return false;
        }

        if (recipe.getBonusResult().isPresent()) {
            ItemStack bonusPreview = recipe.getBonusResult().get().create();
            if (!canInsertIntoSlot(BONUS_SLOT, bonusPreview)) {
                return false;
            }
        }

        return true;
    }

    private boolean canInsertIntoSlot(int slot, ItemStack stackToInsert) {
        ItemStack slotStack = this.items.get(slot);
        if (slotStack.isEmpty()) {
            return true;
        }
        if (!ItemStack.isSameItemSameComponents(slotStack, stackToInsert)) {
            return false;
        }
        return slotStack.getCount() + stackToInsert.getCount() <= slotStack.getMaxStackSize();
    }

    private void craftItem(ServerLevel level, MillstoneRecipe recipe) {
        SingleRecipeInput input = new SingleRecipeInput(this.items.get(INPUT_SLOT));
        ItemStack result = recipe.assemble(input);
        ItemStack bonus = recipe.rollBonus(level.getRandom());

        this.items.get(INPUT_SLOT).shrink(1);

        insertIntoSlot(OUTPUT_SLOT, result);

        if (!bonus.isEmpty()) { insertIntoSlot(BONUS_SLOT, bonus); }
    }

    private void insertIntoSlot(int slot, ItemStack stackToInsert) {
        ItemStack slotStack = this.items.get(slot);
        if (slotStack.isEmpty()) { this.items.set(slot, stackToInsert.copy()); }
        else { slotStack.grow(stackToInsert.getCount()); }
    }

    @Override
    public NonNullList<ItemStack> getItems() { return this.items; }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        ContainerHelper.loadAllItems(input, this.items);
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        ContainerHelper.saveAllItems(output, this.items);
        super.saveAdditional(output);
    }

    @Override
    public boolean stillValid(Player player) { return Container.stillValidBlockEntity(this, player); }

    @Override
    @NonNull
    public Component getDisplayName() { return Component.translatable("block.forechristmas.millstone"); }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int containerId, Inventory inventory, Player player) {
        return new MillstoneMenu(containerId, inventory, this);
    }

    @Override
    public InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (!level.isClientSide() && level.getBlockEntity(pos) instanceof MillstoneBlockEntity millstone) { player.openMenu(millstone); }

        return InteractionResult.SUCCESS;
    }
}
