package net.enderboy500.bellum.data.providers;

import net.enderboy500.bellum.Bellum;
import net.enderboy500.bellum.content.BellumParticleTypes;
import net.enderboy500.enderlib.api.data.ParticleResourceProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.resources.Identifier;

import java.util.ArrayList;
import java.util.List;

public class BellumParticleProvider extends ParticleResourceProvider {
    public BellumParticleProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    protected void generate(Output output) {
        output.accept(BellumParticleTypes.ANCHOR_SWEEP, getNumberedList(Bellum.id("sweeps/anchor_sweep"), 7));
        output.accept(BellumParticleTypes.SHOCKWAVE, getNumberedList(Bellum.id("shockwave"), 7));
    }

    public List<Identifier> getNumberedList(Identifier base, int i) {
        List<Identifier> list = new ArrayList<>();
        for (int j = 0; j < i + 1; j++) {
            list.add(base.withSuffix("_" + String.valueOf(j)));
        }
        return list;
    }

    @Override
    public String getName() {
        return "";
    }
}
