package net.justmoonboy.moon_dungeon.mixin;

import net.justmoonboy.moon_dungeon.MoonGravity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {

    @ModifyVariable(method = "causeFallDamage", at = @At("HEAD"), argsOnly = true, ordinal = 0)
    private float moon_dungeon$scaleFallDistance(float fallDistance) {
        Entity self = (Entity) (Object) this;
        return (float) (fallDistance * MoonGravity.factorFor(self.level()));
    }
}
