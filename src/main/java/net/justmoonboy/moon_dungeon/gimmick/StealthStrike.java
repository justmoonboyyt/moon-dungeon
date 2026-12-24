package net.justmoonboy.moon_dungeon.gimmick;

import net.fabricmc.fabric.api.networking.v1.PlayerLookup;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.justmoonboy.moon_dungeon.item.ModItems;
import net.justmoonboy.moon_dungeon.network.StealthStrikeParticlePayload;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;

public class StealthStrike {

    public static final float DAMAGE_MULTIPLIER = 10f;

    private StealthStrike() {}

    public static float apply(LivingEntity target, DamageSource source, float amount) {

        if (target.level().isClientSide()) return amount;
        if (!(source.getEntity() instanceof Player attacker)) return amount;
        if (!attacker.getOffhandItem().is(ModItems.EARTHSHINE_DAGGER)) return amount;
        if (!attacker.getMainHandItem().is(ModItems.EARTHSHINE_DAGGER)) return amount;
        if (source.getDirectEntity() != attacker) return amount;
        if (!(target instanceof Mob mob)) return amount;
        if (mob.getTarget() == attacker) return amount;

        if (target.level() instanceof ServerLevel level) {
            StealthStrikeParticlePayload payload = new StealthStrikeParticlePayload(
                    target.getX(), target.getY(0.5), target.getZ()
            );

            for (ServerPlayer player : PlayerLookup.tracking(target)) {
                ServerPlayNetworking.send(player, payload);
            }

            level.playSound(null, target.blockPosition(),
                    SoundEvents.AMETHYST_BLOCK_BREAK, SoundSource.PLAYERS, 1.0f, 1.0f);
        }

        return amount * DAMAGE_MULTIPLIER;
    }
}
