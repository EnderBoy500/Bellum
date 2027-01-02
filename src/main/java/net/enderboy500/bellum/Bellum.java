package net.enderboy500.bellum;

import net.enderboy500.bellum.content.*;
import net.enderboy500.bellum.util.BellumDataComponents;
import net.enderboy500.bellum.util.BellumTags;
import net.enderboy500.bellum.util.event.BellumSoundEvents;
import net.enderboy500.enderlib.api.event.CanEntityHealEvent;
import net.enderboy500.enderlib.api.util.EItemUtil;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.item.v1.DefaultItemComponentEvents;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.*;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Bellum implements ModInitializer {
	public static final String MOD_ID = "bellum";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}

	public static final Identifier HELLFORK_TEXTURE = id("textures/entity/hellfork.png");
	public static final Identifier SOULFORK_TEXTURE = id("textures/entity/soulfork.png");
	public static final Identifier PITCHFORK_TEXTURE = id("textures/entity/pitchfork.png");

	public static final Identifier DEFAULT_ANCHOR_CHAIN = id("textures/entity/anchor_chain/default_chain.png");
	public static final Identifier DUNGEONS_ANCHOR_CHAIN = id("textures/entity/anchor_chain/dungeons_chain.png");
	public static final Identifier ENCRUSTED_ANCHOR_CHAIN = id("textures/entity/anchor_chain/encrusted_chain.png");

	//TODO: Add smelting recipe of tools to nuggets

	///Update 1.3.3-26.4
	/// Made Kunais stick to blocks
	/// new textures for anchor
	/// readded skins

	@Override
	public void onInitialize() {
		LOGGER.info("Initializing Bellum");

		BellumItems.loadItems();
		BellumSkins.loadAndRegister();
		BellumCreativeModeTabs.loadCreativeModeTabs();

		BellumEnchantments.loadEnchantments();
		BellumEnchantmentEffects.loadEnchantmentEffects();

		BellumEntities.loadEntities();
		BellumMobEffects.loadMobEffects();
		BellumDamageTypes.loadDamageTypes();

		BellumParticleTypes.loadParticleTypes();

		BellumRecipes.load();

		BellumSoundEvents.loadSoundEvents();
		BellumTags.loadTags();
		BellumDataComponents.loadDataComponents();

		///////////

		LootTableEvents.MODIFY_DROPS.register((holder, context, drops) -> {
			if (holder.is(BuiltInLootTables.BASTION_TREASURE)) {
				if (context.getRandom().nextBoolean() && context.getRandom().nextBoolean() && drops.removeIf(stack -> stack.is(Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE))) {
					drops.add(new ItemStack(BellumItems.HELLFORK_UPGRADE_SMITHING_TEMPLATE));
				}
			}
			if (holder.is(BuiltInLootTables.UNDERWATER_RUIN_BIG)) {
				if (context.getRandom().nextBoolean() && context.getRandom().nextBoolean() && drops.removeIf(stack -> stack.is(Items.FISHING_ROD))) {
					drops.add(new ItemStack(BellumItems.ANCHOR));
				}
			}
		});


		///////////

		DefaultItemComponentEvents.MODIFY.register(modifyContext -> {
			for (Item item : BuiltInRegistries.ITEM.stream().toList()) {
				if ((item instanceof BucketItem || item instanceof PotionItem || item.getDefaultInstance().is(Items.POWDER_SNOW_BUCKET) || item.getDefaultInstance().is(Items.MILK_BUCKET) || item.getDefaultInstance().is(Items.ENCHANTED_BOOK))) {
					modifyContext.modify(item, builder -> builder.set(DataComponents.MAX_STACK_SIZE, 16));
				}
				if ((item instanceof EnderpearlItem || item instanceof SnowballItem || item instanceof EggItem || item instanceof IceBallItem)) {
					modifyContext.modify(item, builder -> builder.set(DataComponents.MAX_STACK_SIZE, 64));
				}
			}
		});


		CanEntityHealEvent.EVENT.register(livingEntity -> {
			return !livingEntity.hasEffect(BellumMobEffects.BLEEDING);
		});

		LOGGER.info("Finished Initializing Bellum");
	}

	public static int getLevel(Level level, ItemStack stack, Identifier enchantKey) {
		return EItemUtil.hasEnchantment(stack, enchantKey.getPath()) ?
				EnchantmentHelper.getEnchantmentsForCrafting(stack)
						.getLevel(level.registryAccess()
								.lookupOrThrow(Registries.ENCHANTMENT)
								.getOrThrow(ResourceKey.create(Registries.ENCHANTMENT, enchantKey))
						)
				: 0;
	}

}