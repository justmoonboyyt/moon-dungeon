package net.justmoonboy.moon_dungeon.mixin;

import net.justmoonboy.moon_dungeon.MoonGravity;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public abstract class EntityMixin {

    @Inject(method = "getGravity", at = @At("RETURN"), cancellable = true)
    private void moon_dungeon$scaleGravity(CallbackInfoReturnable<Double> cir) {
        Entity self = (Entity) (Object) this;
        double factor = MoonGravity.factorFor(self.level());
        if (factor != 1.0) {
            cir.setReturnValue(cir.getReturnValue() * factor);
        }
    }
}
