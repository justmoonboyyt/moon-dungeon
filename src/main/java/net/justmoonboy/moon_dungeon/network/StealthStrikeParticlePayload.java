package net.justmoonboy.moon_dungeon.network;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

public record StealthStrikeParticlePayload(double x, double y, double z) implements CustomPacketPayload {
    public static final Type<StealthStrikeParticlePayload> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath("moon_dungeon", "stealth_strike"));

    public static final StreamCodec<RegistryFriendlyByteBuf, StealthStrikeParticlePayload> CODEC = StreamCodec.composite(
            ByteBufCodecs.DOUBLE, StealthStrikeParticlePayload::x,
            ByteBufCodecs.DOUBLE, StealthStrikeParticlePayload::y,
            ByteBufCodecs.DOUBLE, StealthStrikeParticlePayload::z,
            StealthStrikeParticlePayload::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
