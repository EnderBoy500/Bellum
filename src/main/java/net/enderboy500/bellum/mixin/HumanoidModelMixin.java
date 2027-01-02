package net.enderboy500.bellum.mixin;

import net.enderboy500.bellum.item.LongswordItem;
import net.minecraft.client.model.AnimationUtils;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.world.entity.HumanoidArm;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HumanoidModel.class)
public class HumanoidModelMixin<T extends HumanoidRenderState> {

    @Shadow
    @Final
    public ModelPart rightArm;

    @Shadow
    @Final
    public ModelPart leftArm;

    @Shadow
    @Final
    public ModelPart head;

    @Inject(method = "poseRightArm", at = @At("TAIL"))
    private void bellum$armPosableRight(T state, CallbackInfo ci) {
        if (state.getMainHandItemStack().getItem() instanceof LongswordItem posableItem && state.mainArm == HumanoidArm.RIGHT) {
            if (state.isUsingItem) {
                setLongSwordArmPos(this.rightArm, this.leftArm, this.head, true);
            } else {
                AnimationUtils.animateCrossbowHold(this.rightArm, this.leftArm, this.head, true);
            }
        }
    }
    @Inject(method = "poseLeftArm", at = @At("TAIL"))
    private void bellum$armPosableLeft(T state, CallbackInfo ci) {
        if (state.getMainHandItemStack().getItem() instanceof LongswordItem posableItem && state.mainArm == HumanoidArm.RIGHT) {
            if (state.isUsingItem) {
                setLongSwordArmPos(this.rightArm, this.leftArm, this.head, false);
            } else {
                AnimationUtils.animateCrossbowHold(this.rightArm, this.leftArm, this.head, false);
            }
        }
    }

    @Unique
    private void setLongSwordArmPos(final ModelPart rightArm, final ModelPart leftArm, final ModelPart head, final boolean holdingInRightArm) {
        ModelPart holdingArm = holdingInRightArm ? rightArm : leftArm;
        ModelPart shootingArm = holdingInRightArm ? leftArm : rightArm;
        holdingArm.yRot = (holdingInRightArm ? -0.3F : 0.3F) + head.yRot;
        shootingArm.yRot = (holdingInRightArm ? 0.6F : -0.6F) + head.yRot;
/*        holdingArm.xRot = (-(float)Math.PI / 2F) + head.xRot + 0.1F;
        shootingArm.xRot = -1.5F + head.xRot;*/
    }
}
