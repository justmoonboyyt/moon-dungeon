package net.justmoonboy.moon_dungeon.client;

import net.fabricmc.api.ClientModInitializer;

public class MoonDungeonClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		MoonSkyRenderer.register();
		// This entrypoint is suitable for setting up client-specific logic, such as rendering.
	}
}