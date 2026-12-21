package net.justmoonboy.moon_dungeon;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;

public final class MoonGravity {

    public static final ResourceKey<Level> MOON = ResourceKey.create(
            Registries.DIMENSION,
            ResourceLocation.fromNamespaceAndPath("moon_dungeon", "moon"));

    public static final double FACTOR = 0.25;

    private MoonGravity() {}

    public static double factorFor(Level level) {
        return level != null && level.dimension().equals(MOON) ? FACTOR : 1.0;
    }
}
