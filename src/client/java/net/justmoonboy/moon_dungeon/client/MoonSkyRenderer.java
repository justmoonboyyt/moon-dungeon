package net.justmoonboy.moon_dungeon.client;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.BufferUploader;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.math.Axis;
import net.fabricmc.fabric.api.client.rendering.v1.DimensionRenderingRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;
import org.joml.Matrix4f;

public class MoonSkyRenderer implements DimensionRenderingRegistry.SkyRenderer {

    public static final ResourceKey<Level> MOON = ResourceKey.create(
            Registries.DIMENSION,
            ResourceLocation.fromNamespaceAndPath("moon_dungeon", "moon"));

    private static final String[] FACE_NAMES = {"down", "north", "south", "up", "east", "west"};
    private static final ResourceLocation[] FACES = new ResourceLocation[6];

    static {
        for (int i = 0; i < 6; i++) {
            FACES[i] = ResourceLocation.fromNamespaceAndPath(
                    "moon_dungeon", "textures/sky/moon_" + FACE_NAMES[i] + ".png");
        }
    }

    private static final float SIZE = 100.0F;

    public static void register() {
        DimensionRenderingRegistry.registerSkyRenderer(MOON, new MoonSkyRenderer());
        // The moon has no clouds: an empty renderer replaces the vanilla one.
        DimensionRenderingRegistry.registerCloudRenderer(MOON, context -> {});
    }

    @Override
    public void render(WorldRenderContext context) {
        RenderSystem.enableBlend();
        RenderSystem.disableCull();
        RenderSystem.depthMask(false);
        RenderSystem.setShader(GameRenderer::getPositionTexColorShader);

        for (int face = 0; face < 6; face++) {
            RenderSystem.setShaderTexture(0, FACES[face]);

            Matrix4f matrix = new Matrix4f(context.positionMatrix());
            switch (face) {
                case 1 -> matrix.rotate(Axis.XP.rotationDegrees(90.0F));
                case 2 -> matrix.rotate(Axis.XP.rotationDegrees(-90.0F));
                case 3 -> matrix.rotate(Axis.XP.rotationDegrees(180.0F));
                case 4 -> matrix.rotate(Axis.ZP.rotationDegrees(90.0F));
                case 5 -> matrix.rotate(Axis.ZP.rotationDegrees(-90.0F));
                default -> { }
            }

            BufferBuilder buffer = Tesselator.getInstance()
                    .begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
            buffer.addVertex(matrix, -SIZE, -SIZE, -SIZE).setUv(0.0F, 0.0F).setColor(255, 255, 255, 255);
            buffer.addVertex(matrix, -SIZE, -SIZE,  SIZE).setUv(0.0F, 1.0F).setColor(255, 255, 255, 255);
            buffer.addVertex(matrix,  SIZE, -SIZE,  SIZE).setUv(1.0F, 1.0F).setColor(255, 255, 255, 255);
            buffer.addVertex(matrix,  SIZE, -SIZE, -SIZE).setUv(1.0F, 0.0F).setColor(255, 255, 255, 255);
            BufferUploader.drawWithShader(buffer.buildOrThrow());
        }

        RenderSystem.depthMask(true);
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }
}
