package net.enderboy500.bellum.data;

import net.enderboy500.bellum.content.BellumEnchantments;
import net.enderboy500.bellum.data.providers.*;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;

public class BellumDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();

		pack.addProvider(BellumAdvancementProvider::new);
		pack.addProvider(BellumItemTagProvider::new);
		pack.addProvider(BellumEntityTagProvider::new);
		pack.addProvider(BellumModelProvider::new);
		pack.addProvider(BellumDynamicRegistryProvider::new);
		pack.addProvider(BellumParticleProvider::new);
		pack.addProvider(BellumRecipeGenerator::new);
	}

	@Override
	public void buildRegistry(RegistrySetBuilder registryBuilder) {
		registryBuilder.add(Registries.ENCHANTMENT, BellumEnchantments::bootstrap);
	}
}
