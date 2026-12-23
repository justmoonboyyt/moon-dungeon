package net.justmoonboy.moon_dungeon.client;

import foundry.veil.api.client.render.VeilRenderSystem;
import foundry.veil.api.quasar.particle.ParticleEmitter;
import foundry.veil.api.quasar.particle.ParticleSystemManager;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.justmoonboy.moon_dungeon.network.StealthStrikeParticlePayload;
import net.minecraft.resources.ResourceLocation;

public class MoonDungeonClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		MoonSkyRenderer.register();

		ClientPlayNetworking.registerGlobalReceiver(StealthStrikeParticlePayload.TYPE, (payload, context) -> {
			context.client().execute(() -> {
				ParticleSystemManager manager = VeilRenderSystem.renderer().getParticleManager();
				ParticleEmitter emitter = manager.createEmitter(
						ResourceLocation.fromNamespaceAndPath("moon_dungeon", "stealth_strike")
				);
				if (emitter != null) {
					emitter.setPosition(payload.x(), payload.y(), payload.z());
					manager.addParticleSystem(emitter);
				}
			});
		});
	}
}