package net.justmoonboy.moon_dungeon.client.mixin;

import net.justmoonboy.moon_dungeon.MoonGravity;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Particle.class)
public abstract class ParticleMixin {

    @Shadow protected float gravity;
    @Shadow @Final protected ClientLevel level;

    @Unique private float moon_dungeon$realGravity;

    @Inject(method = "tick", at = @At("HEAD"))
    private void moon_dungeon$lowerGravity(CallbackInfo ci) {
        this.moon_dungeon$realGravity = this.gravity;
        this.gravity = (float) (this.gravity * MoonGravity.factorFor(this.level));
    }

    @Inject(method = "tick", at = @At("RETURN"))
    private void moon_dungeon$restoreGravity(CallbackInfo ci) {
        this.gravity = this.moon_dungeon$realGravity;
    }
}
