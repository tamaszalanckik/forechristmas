package com.forechristmas.Menu;

import com.forechristmas.Types.ModMenuTypes;

import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public class MillstoneMenu extends AbstractContainerMenu {

    private static final int SLOTS_COUNT = 3;

    private static final int CONTAINER_START_X = 62;
    private static final int CONTAINER_START_Y = 17;

    private static final int INVENTORY_START_X = 8;
    private static final int INVENTORY_START_Y = 84;

    private final Container container;

    public MillstoneMenu(final int containerId, final Inventory inventory) {
        this(containerId, inventory, new SimpleContainer(SLOTS_COUNT));
    }

    public MillstoneMenu(final int containerId, final Inventory inventory, final Container container) {
        super(ModMenuTypes.MILLSTONE, containerId);
        checkContainerSize(container, SLOTS_COUNT);
        this.container = container;

        container.startOpen(inventory.player);

        this.addSlots();

        this.addStandardInventorySlots(inventory, INVENTORY_START_X, INVENTORY_START_Y);
    }

    private void addSlots() {
        this.addSlot(new Slot(this.container, 1, CONTAINER_START_X, CONTAINER_START_Y));
        this.addSlot(new Slot(this.container, 2, CONTAINER_START_X + SLOT_SIZE, CONTAINER_START_Y));
        this.addSlot(new Slot(this.container, 3, CONTAINER_START_X + SLOT_SIZE * 2, CONTAINER_START_Y));
    }

    @Override
    public ItemStack quickMoveStack(Player player, int slotIndex) {
        return null;
    }

    @Override
    public boolean stillValid(Player player) {
        return this.container.stillValid(player);
    }

    @Override
    public void removed(Player player) {
        super.removed(player);
        this.container.stopOpen(player);
    }
}
