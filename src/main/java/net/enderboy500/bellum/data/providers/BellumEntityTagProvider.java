package net.enderboy500.bellum.data.providers;

import net.enderboy500.bellum.util.BellumTags;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.world.entity.EntityTypeIds;

import java.util.concurrent.CompletableFuture;

public class BellumEntityTagProvider extends FabricTagsProvider.EntityTypeTagsProvider {
    public BellumEntityTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        builder(EntityTypeTags.SENSITIVE_TO_IMPALING)
                .add(EntityTypeIds.DROWNED)
        ;
        builder(BellumTags.DROPS_SHOCKWAVE)
                .add(EntityTypeIds.DROWNED)
        ;
        builder(BellumTags.DROPS_ATTUNING)
                .add(EntityTypeIds.ELDER_GUARDIAN)
        ;
    }
}
