package net.enderboy500.bellum.content;

import net.enderboy500.bellum.Bellum;
import net.enderboy500.bellum.item.*;
import net.enderboy500.bellum.projectile.AnchorItem;
import net.enderboy500.bellum.projectile.HellforkItem;
import net.enderboy500.bellum.projectile.KunaiItem;
import net.enderboy500.bellum.projectile.PitchforkItem;
import net.enderboy500.bellum.util.SmithingTemplateUtil;
import net.enderboy500.enderlib.api.registry.EItemRegistry;
import net.enderboy500.enderlib.impl.item.component.EnderLibComponents;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.component.Weapon;

import java.util.function.Function;

public class BellumItems {
    static EItemRegistry registry = new EItemRegistry(Bellum.MOD_ID, false);

    public static final Item WOODEN_SICKLE = register(BellumItemIds.WOODEN_SICKLE.identifier().getPath(), properties -> new SickleItem(ToolMaterial.WOOD, 0.25f, -2.8f, properties),
            new Item.Properties().stacksTo(1).component(EnderLibComponents.HAS_SWEEP_ATTACK, true));
    public static final Item STONE_SICKLE = register(BellumItemIds.STONE_SICKLE.identifier().getPath(), properties -> new SickleItem(ToolMaterial.STONE, 0.25f, -2.8f, properties),
            new Item.Properties().stacksTo(1).component(EnderLibComponents.HAS_SWEEP_ATTACK, true));
    public static final Item COPPER_SICKLE = register(BellumItemIds.COPPER_SICKLE.identifier().getPath(), properties -> new SickleItem(ToolMaterial.COPPER, 0.25f, -2.8f, properties),
            new Item.Properties().stacksTo(1).component(EnderLibComponents.HAS_SWEEP_ATTACK, true));
    public static final Item IRON_SICKLE = register(BellumItemIds.IRON_SICKLE.identifier().getPath(), properties -> new SickleItem(ToolMaterial.IRON, 0.25f, -2.8f, properties),
            new Item.Properties().stacksTo(1).component(EnderLibComponents.HAS_SWEEP_ATTACK, true));
    public static final Item GOLDEN_SICKLE = register(BellumItemIds.GOLDEN_SICKLE.identifier().getPath(), properties -> new SickleItem(ToolMaterial.GOLD, 0.25f, -2.8f, properties),
            new Item.Properties().stacksTo(1).component(EnderLibComponents.HAS_SWEEP_ATTACK, true));
    public static final Item DIAMOND_SICKLE = register(BellumItemIds.DIAMOND_SICKLE.identifier().getPath(), properties -> new SickleItem(ToolMaterial.DIAMOND, 0.25f, -2.8f, properties),
            new Item.Properties().stacksTo(1).component(EnderLibComponents.HAS_SWEEP_ATTACK, true));
    public static final Item NETHERITE_SICKLE = register(BellumItemIds.NETHERITE_SICKLE.identifier().getPath(), properties -> new SickleItem(ToolMaterial.NETHERITE, 0.25f, -2.8f, properties),
            new Item.Properties().stacksTo(1).fireResistant().component(EnderLibComponents.HAS_SWEEP_ATTACK, true));

    public static final Item WOODEN_SCYTHE = register(BellumItemIds.WOODEN_SCYTHE.identifier().getPath(), properties -> new ScytheItem(ToolMaterial.WOOD, properties),
            new Item.Properties());
    public static final Item STONE_SCYTHE = register(BellumItemIds.STONE_SCYTHE.identifier().getPath(), properties -> new ScytheItem(ToolMaterial.STONE, properties),
            new Item.Properties());
    public static final Item COPPER_SCYTHE = register(BellumItemIds.COPPER_SCYTHE.identifier().getPath(), properties -> new ScytheItem(ToolMaterial.COPPER, properties),
            new Item.Properties());
    public static final Item IRON_SCYTHE = register(BellumItemIds.IRON_SCYTHE.identifier().getPath(), properties -> new ScytheItem(ToolMaterial.IRON, properties),
            new Item.Properties());
    public static final Item GOLDEN_SCYTHE = register(BellumItemIds.GOLDEN_SCYTHE.identifier().getPath(), properties -> new ScytheItem(ToolMaterial.GOLD, properties),
            new Item.Properties());
    public static final Item DIAMOND_SCYTHE = register(BellumItemIds.DIAMOND_SCYTHE.identifier().getPath(), properties -> new ScytheItem(ToolMaterial.DIAMOND, properties),
            new Item.Properties());
    public static final Item NETHERITE_SCYTHE = register(BellumItemIds.NETHERITE_SCYTHE.identifier().getPath(), properties -> new ScytheItem(ToolMaterial.NETHERITE, properties),
            new Item.Properties().fireResistant());

    public static final Item WOODEN_DAGGER = register(BellumItemIds.WOODEN_DAGGER.identifier().getPath(), Item::new, new Item.Properties().sword(ToolMaterial.WOOD, 2.25f, -2).delayedHolderComponent(DataComponents.DAMAGE_TYPE, BellumDamageTypes.STABBED));
    public static final Item COPPER_DAGGER = register(BellumItemIds.COPPER_DAGGER.identifier().getPath(), Item::new, new Item.Properties().sword(ToolMaterial.COPPER, 2, -1.8f).delayedHolderComponent(DataComponents.DAMAGE_TYPE, BellumDamageTypes.STABBED));
    public static final Item STONE_DAGGER = register(BellumItemIds.STONE_DAGGER.identifier().getPath(), Item::new, new Item.Properties().sword(ToolMaterial.STONE, 2, -2).delayedHolderComponent(DataComponents.DAMAGE_TYPE, BellumDamageTypes.STABBED));
    public static final Item GOLDEN_DAGGER = register(BellumItemIds.GOLDEN_DAGGER.identifier().getPath(), Item::new, new Item.Properties().sword(ToolMaterial.GOLD, 2.25f, -1.8f).delayedHolderComponent(DataComponents.DAMAGE_TYPE, BellumDamageTypes.STABBED));
    public static final Item IRON_DAGGER = register(BellumItemIds.IRON_DAGGER.identifier().getPath(), Item::new, new Item.Properties().sword(ToolMaterial.IRON, 2.75f, -2));
    public static final Item DIAMOND_DAGGER = register(BellumItemIds.DIAMOND_DAGGER.identifier().getPath(), Item::new, new Item.Properties().sword(ToolMaterial.DIAMOND, 1.5f, -2).delayedHolderComponent(DataComponents.DAMAGE_TYPE, BellumDamageTypes.STABBED));
    public static final Item NETHERITE_DAGGER = register(BellumItemIds.NETHERITE_DAGGER.identifier().getPath(), Item::new, new Item.Properties().sword(ToolMaterial.NETHERITE, 1.25f, -2).fireResistant().delayedHolderComponent(DataComponents.DAMAGE_TYPE, BellumDamageTypes.STABBED));



    public static final Item WOODEN_KUNAI = KunaiItem.registerKunai(BellumItemIds.WOODEN_KUNAI.identifier().getPath(), 2.5f, false);
    public static final Item COPPER_KUNAI = KunaiItem.registerKunai(BellumItemIds.COPPER_KUNAI.identifier().getPath(), 3f, false);
    public static final Item STONE_KUNAI = KunaiItem.registerKunai(BellumItemIds.STONE_KUNAI.identifier().getPath(), 3f, false);
    public static final Item GOLDEN_KUNAI = KunaiItem.registerKunai(BellumItemIds.GOLDEN_KUNAI.identifier().getPath(), 3.25f, false);
    public static final Item IRON_KUNAI = KunaiItem.registerKunai(BellumItemIds.IRON_KUNAI.identifier().getPath(), 3.5f, false);
    public static final Item DIAMOND_KUNAI = KunaiItem.registerKunai(BellumItemIds.DIAMOND_KUNAI.identifier().getPath(), 3.75f, false);
    public static final Item NETHERITE_KUNAI = KunaiItem.registerKunai(BellumItemIds.NETHERITE_KUNAI.identifier().getPath(), 4f, true);

    public static final Item WOODEN_BATTLE_AXE = register(BellumItemIds.WOODEN_BATTLE_AXE.identifier().getPath(), (properties) -> new BattleAxeItem(ToolMaterial.WOOD, 6.5f, -3.2F, properties), new Item.Properties());
    public static final Item COPPER_BATTLE_AXE = register(BellumItemIds.COPPER_BATTLE_AXE.identifier().getPath(), (properties) -> new BattleAxeItem(ToolMaterial.COPPER, 6.5f, -3.2F, properties), new Item.Properties());
    public static final Item STONE_BATTLE_AXE = register(BellumItemIds.STONE_BATTLE_AXE.identifier().getPath(), (properties) -> new BattleAxeItem(ToolMaterial.STONE, 6.5f, -3.2F, properties), new Item.Properties());
    public static final Item GOLDEN_BATTLE_AXE = register(BellumItemIds.GOLDEN_BATTLE_AXE.identifier().getPath(), (properties) -> new BattleAxeItem(ToolMaterial.GOLD, 6.5f, -3.2F, properties), new Item.Properties());
    public static final Item IRON_BATTLE_AXE = register(BellumItemIds.IRON_BATTLE_AXE.identifier().getPath(), (properties) -> new BattleAxeItem(ToolMaterial.IRON, 6.5f, -3.2F, properties), new Item.Properties());
    public static final Item DIAMOND_BATTLE_AXE = register(BellumItemIds.DIAMOND_BATTLE_AXE.identifier().getPath(), (properties) -> new BattleAxeItem(ToolMaterial.DIAMOND, 6.5f, -3.2F, properties), new Item.Properties());
    public static final Item NETHERITE_BATTLE_AXE = register(BellumItemIds.NETHERITE_BATTLE_AXE.identifier().getPath(), (properties) -> new BattleAxeItem(ToolMaterial.NETHERITE, 6.5f, -3.2F, properties), new Item.Properties());

    public static final Item HELLFORK = register(BellumItemIds.HELLFORK.identifier().getPath(), HellforkItem::new, new Item.Properties().rarity(Rarity.EPIC).repairable(Items.BLAZE_ROD).durability(684).attributes(HellforkItem.createAttributes()).component(DataComponents.TOOL, HellforkItem.createToolProperties()).enchantable(1).component(DataComponents.WEAPON, new Weapon(1)));
    public static final Item PITCHFORK = register(BellumItemIds.PITCHFORK.identifier().getPath(), PitchforkItem::new, new Item.Properties().rarity(Rarity.COMMON).repairable(Items.IRON_INGOT).durability(84).attributes(PitchforkItem.createAttributes()).component(DataComponents.TOOL, PitchforkItem.createToolProperties()).enchantable(1).component(DataComponents.WEAPON, new Weapon(1)));
    public static final Item ANCHOR = register(BellumItemIds.ANCHOR.identifier().getPath(), AnchorItem::new, new Item.Properties().rarity(Rarity.EPIC).durability(765).component(EnderLibComponents.HAS_SWEEP_ATTACK, true));


    public static final Item HELLFORK_UPGRADE_SMITHING_TEMPLATE = register(BellumItemIds.HELLFORK_UPGRADE_SMITHING_TEMPLATE.identifier().getPath(), SmithingTemplateUtil::createHellforkUpgradeTemplate, (new Item.Properties()).rarity(Rarity.RARE).fireResistant());

    public static final Item WOODEN_LONGSWORD = register(BellumItemIds.WOODEN_LONGSWORD.identifier().getPath(), properties -> new LongswordItem(ToolMaterial.WOOD, properties, 0.2f),
            new Item.Properties());
    public static final Item STONE_LONGSWORD = register(BellumItemIds.STONE_LONGSWORD.identifier().getPath(), properties -> new LongswordItem(ToolMaterial.STONE, properties, 0.2f),
            new Item.Properties());
    public static final Item COPPER_LONGSWORD = register(BellumItemIds.COPPER_LONGSWORD.identifier().getPath(), properties -> new LongswordItem(ToolMaterial.COPPER, properties, 0.3f),
            new Item.Properties());
    public static final Item IRON_LONGSWORD = register(BellumItemIds.IRON_LONGSWORD.identifier().getPath(), properties -> new LongswordItem(ToolMaterial.IRON, properties, 0.4f),
            new Item.Properties());
    public static final Item GOLDEN_LONGSWORD = register(BellumItemIds.GOLDEN_LONGSWORD.identifier().getPath(), properties -> new LongswordItem(ToolMaterial.GOLD, properties, 0.5f),
            new Item.Properties());
    public static final Item DIAMOND_LONGSWORD = register(BellumItemIds.DIAMOND_LONGSWORD.identifier().getPath(), properties -> new LongswordItem(ToolMaterial.DIAMOND, properties, 0.6f),
            new Item.Properties());
    public static final Item NETHERITE_LONGSWORD = register(BellumItemIds.NETHERITE_LONGSWORD.identifier().getPath(), properties -> new LongswordItem(ToolMaterial.NETHERITE, properties, 0.8f),
            new Item.Properties().fireResistant());

    public static final Item COPPER_SCRIBE = register(BellumItemIds.COPPER_SCRIBE.identifier().getPath(), properties -> new ScribeItem(ToolMaterial.COPPER, properties), new Item.Properties());
    public static final Item IRON_SCRIBE = register(BellumItemIds.IRON_SCRIBE.identifier().getPath(), properties -> new ScribeItem(ToolMaterial.IRON, properties), new Item.Properties());
    public static final Item GOLDEN_SCRIBE = register(BellumItemIds.GOLDEN_SCRIBE.identifier().getPath(), properties -> new ScribeItem(ToolMaterial.GOLD, properties), new Item.Properties());
    public static final Item NETHERITE_SCRIBE = register(BellumItemIds.NETHERITE_SCRIBE.identifier().getPath(), properties -> new ScribeItem(ToolMaterial.NETHERITE, properties), new Item.Properties());

    public static Item register(String id, Function<Item.Properties, Item> itemFactory, Item.Properties settings) {
        return registry.registerItem(id, itemFactory, settings);
    }

    public static void loadItems() {}
}
