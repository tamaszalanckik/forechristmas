package com.forechristmas.Slots;

import net.minecraft.world.Container;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public class MillstoneOutputSlot extends Slot {

    public MillstoneOutputSlot(Container container, int slot, int x, int y) { super(container, slot, x, y); }

    @Override
    public boolean mayPlace(ItemStack itemStack) { return false; }

    @Override
    public boolean isFake() { return true; }
}
