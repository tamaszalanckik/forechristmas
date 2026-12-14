package com.forechristmas.Types;

import com.forechristmas.Forechristmas;
import com.forechristmas.Menu.MillstoneMenu;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;

public class ModMenuTypes {
    public static void initialize() {}

    public static final MenuType<MillstoneMenu> MILLSTONE = register("millstone", MillstoneMenu::new);

    public static <T extends AbstractContainerMenu> MenuType<T> register(
        String name,
        MenuType.MenuSupplier<T> constructor
    ) {
        return Registry.register(BuiltInRegistries.MENU, Forechristmas.id(name), new MenuType<>(constructor, FeatureFlagSet.of()));
    }
}
