package dev.astral.artisan.client.renderer;

import net.minecraft.block.BlockState;
import net.minecraft.client.render.model.BakedModel;
import net.minecraft.client.render.model.BakedQuad;
//? if 1.21.1 {
import net.minecraft.client.render.model.json.ModelOverrideList;
//?}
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

            for (int i = 0; i < 4; i++) {
                int vertexIndex = i * 8;

                float normalizedU = (Float.intBitsToFloat(vertexData[vertexIndex + 4]) - oldSprite.getMinU()) / (oldSprite.getMaxU() - oldSprite.getMinU());
                float normalizedV = (Float.intBitsToFloat(vertexData[vertexIndex + 5]) - oldSprite.getMinV()) / (oldSprite.getMaxV() - oldSprite.getMinV());

                vertexData[vertexIndex + 4] = Float.floatToRawIntBits(targetSprite.getMinU() + normalizedU * (targetSprite.getMaxU() - targetSprite.getMinU()));
                vertexData[vertexIndex + 5] = Float.floatToRawIntBits(targetSprite.getMinV() + normalizedV * (targetSprite.getMaxV() - targetSprite.getMinV()));
            }

            //? if 1.21.1 {
            modifiedQuads.add(new BakedQuad(
                    vertexData,
                    quad.getColorIndex(),
                    quad.getFace(),
                    targetSprite,
                    quad.hasShade()
            ));
            //?} else {
            /*modifiedQuads.add(new BakedQuad(
                    vertexData,
                    quad.getTintIndex(),
                    quad.getFace(),
                    targetSprite,
                    quad.hasShade(),
                    quad.getLightEmission()
            ));
            *///?}
        }
        return modifiedQuads;
    }

    @Override
    public boolean useAmbientOcclusion() { return original.useAmbientOcclusion(); }
    @Override
    public boolean hasDepth() { return original.hasDepth(); }
    @Override
    public boolean isSideLit() { return original.isSideLit(); }
    //? if 1.21.1 {
    @Override
    public boolean isBuiltin() { return original.isBuiltin(); }
    @Override
    public ModelOverrideList getOverrides() { return original.getOverrides(); }
    //?}
    @Override
    public Sprite getParticleSprite() { return targetSprite; }
    @Override
    public ModelTransformation getTransformation() { return original.getTransformation(); }
}