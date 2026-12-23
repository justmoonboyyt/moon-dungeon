package net.justmoonboy.moon_dungeon;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.justmoonboy.moon_dungeon.block.ModBlocks;
import net.justmoonboy.moon_dungeon.item.ModItems;
import net.justmoonboy.moon_dungeon.network.StealthStrikeParticlePayload;
import net.minecraft.resources.ResourceLocation;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MoonDungeon implements ModInitializer {
	public static final String MOD_ID = "moon_dungeon";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.

		LOGGER.info("Hello Fabric world!");

		ModBlocks.initialize();
		ModItems.initialize();
		PayloadTypeRegistry.playS2C().register(
				StealthStrikeParticlePayload.TYPE,
				StealthStrikeParticlePayload.CODEC
		);
	}

	public static ResourceLocation id(String path) {
		return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
	}
}
