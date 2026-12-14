package com.forechristmas.client;

import com.forechristmas.Types.ModMenuTypes;
import com.forechristmas.client.Screen.MillstoneScreen;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.gui.screens.MenuScreens;

public class ForechristmasClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		// This entrypoint is suitable for setting up client-specific logic, such as rendering.
		MenuScreens.register(ModMenuTypes.MILLSTONE, MillstoneScreen::new);
	}
}