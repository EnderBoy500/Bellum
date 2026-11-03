package net.enderboy500.bellum.mixin;

import net.enderboy500.bellum.Bellum;
import net.enderboy500.bellum.content.BellumExperimentalContent;
import net.enderboy500.bellum.content.BellumItems;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(HumanoidArmorLayer.class)
public class HumanoidArmorLayerMixin {
    @Inject(method = "shouldRender(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/entity/EquipmentSlot;)Z", at = @At("RETURN"), cancellable = true)
    private static void goggles$render(ItemStack itemStack, EquipmentSlot equipmentSlot, CallbackInfoReturnable<Boolean> cir) {
        if (Bellum.experimentalEnabled)
            if (itemStack.is(BellumExperimentalContent.GOGGLES)) cir.setReturnValue(false);
    }
}
