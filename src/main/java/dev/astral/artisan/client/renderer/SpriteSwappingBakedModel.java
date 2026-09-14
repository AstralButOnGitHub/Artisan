package dev.astral.artisan.client.renderer;

import net.minecraft.block.BlockState;
import net.minecraft.client.render.model.BakedModel;
import net.minecraft.client.render.model.BakedQuad;
import net.minecraft.client.render.model.json.ModelOverrideList;
import net.minecraft.client.render.model.json.ModelTransformation;
import net.minecraft.client.texture.Sprite;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SpriteSwappingBakedModel implements BakedModel {
    private final BakedModel original;
    private final Sprite targetSprite;

    public SpriteSwappingBakedModel(BakedModel original, Sprite targetSprite) {
        this.original = original;
        this.targetSprite = targetSprite;
    }

    @Override
    public List<BakedQuad> getQuads(@Nullable BlockState state, @Nullable Direction face, Random random) {
        List<BakedQuad> originalQuads = original.getQuads(state, face, random);
        List<BakedQuad> modifiedQuads = new ArrayList<>(originalQuads.size());

        for (BakedQuad quad : originalQuads) {
            Sprite oldSprite = quad.getSprite();
            int[] vertexData = Arrays.copyOf(quad.getVertexData(), quad.getVertexData().length);

            // Standard block format has 8 ints per vertex.
            // The U and V coordinates are stored at indexes 4 and 5.
            for (int i = 0; i < 4; i++) {
                int vertexIndex = i * 8;

                float oldU = Float.intBitsToFloat(vertexData[vertexIndex + 4]);
                float oldV = Float.intBitsToFloat(vertexData[vertexIndex + 5]);

                // 1. Un-bake the original coordinates (returns 0.0 to 1.0)
                float normalizedU = (oldU - oldSprite.getMinU()) / (oldSprite.getMaxU() - oldSprite.getMinU());
                float normalizedV = (oldV - oldSprite.getMinV()) / (oldSprite.getMaxV() - oldSprite.getMinV());

                // 2. Re-bake using the new sprite's location on the atlas
                float newU = targetSprite.getMinU() + normalizedU * (targetSprite.getMaxU() - targetSprite.getMinU());
                float newV = targetSprite.getMinV() + normalizedV * (targetSprite.getMaxV() - targetSprite.getMinV());

                // 3. Write back to the array
                vertexData[vertexIndex + 4] = Float.floatToRawIntBits(newU);
                vertexData[vertexIndex + 5] = Float.floatToRawIntBits(newV);
            }

            modifiedQuads.add(new BakedQuad(
                    vertexData,
                    quad.getColorIndex(),
                    quad.getFace(),
                    targetSprite,
                    quad.hasShade()
            ));
        }
        return modifiedQuads;
    }

    @Override
    public boolean useAmbientOcclusion() { return original.useAmbientOcclusion(); }
    @Override
    public boolean hasDepth() { return original.hasDepth(); }
    @Override
    public boolean isSideLit() { return original.isSideLit(); }
    @Override
    public boolean isBuiltin() { return original.isBuiltin(); }
    @Override
    public Sprite getParticleSprite() { return targetSprite; }
    @Override
    public ModelTransformation getTransformation() { return original.getTransformation(); }
    @Override
    public ModelOverrideList getOverrides() { return original.getOverrides(); }
}