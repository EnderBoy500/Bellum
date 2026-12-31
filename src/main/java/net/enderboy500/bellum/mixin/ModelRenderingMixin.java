package net.enderboy500.bellum.mixin;

import com.mojang.serialization.MapCodec;
import net.enderboy500.bellum.Bellum;
import net.enderboy500.bellum.client.entity.renderer.HellforkSpecialRenderer;
import net.enderboy500.bellum.client.entity.renderer.PitchforkSpecialRenderer;
import net.enderboy500.bellum.client.entity.renderer.SoulforkSpecialRenderer;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.minecraft.client.renderer.special.SpecialModelRenderers;
import net.minecraft.core.Registry;
import net.minecraft.core.WritableRegistry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SpecialModelRenderers.class)
public abstract class ModelRenderingMixin {

    @Inject(method = "bootstrap", at = @At("HEAD"))
    private static void addSpecialModel(WritableRegistry<MapCodec<? extends SpecialModelRenderer.Unbaked<?>>> registry, CallbackInfo ci) {
        Registry.register(registry, Bellum.id("hellfork"), HellforkSpecialRenderer.Unbaked.MAP_CODEC);
        Registry.register(registry, Bellum.id("soulfork"), SoulforkSpecialRenderer.Unbaked.MAP_CODEC);
        Registry.register(registry, Bellum.id("pitchfork"), PitchforkSpecialRenderer.Unbaked.MAP_CODEC);
    }
}
