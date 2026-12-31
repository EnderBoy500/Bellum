package net.enderboy500.bellum.client.entity.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Transformation;
import com.mojang.serialization.MapCodec;
import net.enderboy500.bellum.Bellum;
import net.enderboy500.bellum.client.entity.BellumEntityModelLayers;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.object.projectile.TridentModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.special.NoDataSpecialModelRenderer;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.minecraft.util.Unit;
import org.joml.Quaternionfc;
import org.joml.Vector3f;
import org.joml.Vector3fc;

import java.util.function.Consumer;

public class SoulforkSpecialRenderer implements NoDataSpecialModelRenderer {
    public static final Transformation DEFAULT_TRANSFORMATION = new Transformation((Vector3fc)null, (Quaternionfc)null, new Vector3f(1.0F, -1.0F, -1.0F), (Quaternionfc)null);
    private final TridentModel model;

    public SoulforkSpecialRenderer(TridentModel tridentModel) {
        this.model = tridentModel;
    }

    @Override
    public void submit(PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int lightCoords, int overlayCoords, boolean hasFoil, int outlineColor) {
        if (hasFoil) {
            submitNodeCollector.submitModel(this.model, Unit.INSTANCE, poseStack, RenderTypes.entitySolidGlint(Bellum.SOULFORK_TEXTURE), lightCoords, overlayCoords, outlineColor);
        } else {
            submitNodeCollector.submitModel(this.model, Unit.INSTANCE, poseStack, Bellum.SOULFORK_TEXTURE, lightCoords, overlayCoords, outlineColor);
        }
    }
    @Override
    public void getExtents(final Consumer<Vector3fc> output) {
        PoseStack poseStack = new PoseStack();
        this.model.root().getExtentsForGui(poseStack, output);
    }

    @Environment(EnvType.CLIENT)
    public static record Unbaked() implements NoDataSpecialModelRenderer.Unbaked {
        public static final MapCodec<SoulforkSpecialRenderer.Unbaked> MAP_CODEC = MapCodec.unit(new SoulforkSpecialRenderer.Unbaked());

        public Unbaked() {
        }

        public MapCodec<SoulforkSpecialRenderer.Unbaked> type() {
            return MAP_CODEC;
        }

        public SoulforkSpecialRenderer bake(SpecialModelRenderer.BakingContext bakingContext) {
            return new SoulforkSpecialRenderer(new TridentModel(bakingContext.entityModelSet().bakeLayer(BellumEntityModelLayers.HELLFORK)));
        }
    }
}
