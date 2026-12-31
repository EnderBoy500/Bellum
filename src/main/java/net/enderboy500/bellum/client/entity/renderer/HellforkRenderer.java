package net.enderboy500.bellum.client.entity.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.enderboy500.bellum.Bellum;
import net.enderboy500.bellum.client.entity.BellumEntityModelLayers;
import net.enderboy500.bellum.client.entity.state.TrownHellforkRenderState;
import net.enderboy500.bellum.projectile.ThrownHellfork;
import net.minecraft.client.model.object.projectile.TridentModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Unit;

public class HellforkRenderer extends EntityRenderer<ThrownHellfork, TrownHellforkRenderState> {
    public static final Identifier TRIDENT_LOCATION = Bellum.id("textures/entity/hellfork.png");
    private final TridentModel model;

    public HellforkRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.model = new TridentModel(context.bakeLayer(BellumEntityModelLayers.HELLFORK));
    }

    public void submit(TrownHellforkRenderState thrownTridentRenderState, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState cameraRenderState) {
        poseStack.pushPose();
        poseStack.rotateDegrees(Axis.YP, thrownTridentRenderState.yRot - 90.0F);
        poseStack.rotateDegrees(Axis.ZP, thrownTridentRenderState.xRot + 90.0F);
        if (thrownTridentRenderState.isFoil) {
            submitNodeCollector.submitModel(this.model, Unit.INSTANCE, poseStack, RenderTypes.entitySolidGlint(thrownTridentRenderState.texture), thrownTridentRenderState.lightCoords, OverlayTexture.NO_OVERLAY, thrownTridentRenderState.outlineColor);
        } else {
            submitNodeCollector.submitModel(this.model, Unit.INSTANCE, poseStack, thrownTridentRenderState.texture, thrownTridentRenderState.lightCoords, OverlayTexture.NO_OVERLAY, thrownTridentRenderState.outlineColor);
        }

        poseStack.popPose();
        super.submit(thrownTridentRenderState, poseStack, submitNodeCollector, cameraRenderState);
    }

    public TrownHellforkRenderState createRenderState() {
        return new TrownHellforkRenderState();
    }

    public void extractRenderState(ThrownHellfork thrownTrident, TrownHellforkRenderState thrownTridentRenderState, float f) {
        super.extractRenderState(thrownTrident, thrownTridentRenderState, f);
        thrownTridentRenderState.yRot = thrownTrident.getYRot(f);
        thrownTridentRenderState.xRot = thrownTrident.getXRot(f);
        thrownTridentRenderState.isFoil = thrownTrident.isFoil();
        thrownTridentRenderState.texture = thrownTrident.getTexture();
    }
}