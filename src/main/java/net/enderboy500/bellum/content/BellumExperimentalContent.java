package net.enderboy500.bellum.content;

import net.enderboy500.bellum.Bellum;
import net.enderboy500.bellum.item.GogglesItem;
import net.enderboy500.bellum.util.BellumDataComponents;
import net.enderboy500.enderlib.registry.template.EItemRegistry;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;

import java.util.function.Function;

public class BellumExperimentalContent {
    public static final Item GOGGLES = register("goggles", GogglesItem::new, new Item.Properties().stacksTo(1));

    public static final Item LENS = register("lens", Item::new, new Item.Properties().stacksTo(16));
    public static final Item TRUE_SIGHT_LENS = register("true_sight_lens", Item::new, new Item.Properties().stacksTo(16).component(BellumDataComponents.SHADER_EFFECT, Bellum.id("blue_overlay")));
    public static final Item ECHO_LENS = register("echo_lens", Item::new, new Item.Properties().stacksTo(16).component(BellumDataComponents.SHADER_EFFECT, Bellum.id("blue_overlay")));
    public static final Item SPECTRAL_LENS = register("spectral_lens", Item::new, new Item.Properties().stacksTo(16).component(BellumDataComponents.SHADER_EFFECT, Bellum.id("green_overlay")));
    public static final Item TRACKING_LENS = register("tracking_lens", Item::new, new Item.Properties().stacksTo(16).component(BellumDataComponents.SHADER_EFFECT, Bellum.id("yellow_overlay")));
    public static final Item RECONNAISSANCE_LENS = register("reconnaissance_lens", Item::new, new Item.Properties().stacksTo(16).component(BellumDataComponents.SHADER_EFFECT, Bellum.id("purple_overlay")));
    public static final Item OCTONOCULAR_LENS = register("octonocular_lens", Item::new, new Item.Properties().stacksTo(16).component(BellumDataComponents.SHADER_EFFECT, Identifier.withDefaultNamespace("spider")));
    public static final Item CHROMATIC_INVERSION_LENS = register("chromatic_inversion_lens", Item::new, new Item.Properties().stacksTo(16).component(BellumDataComponents.SHADER_EFFECT, Identifier.withDefaultNamespace("invert")));
    public static final Item CREEPER_LENS = register("creeper_lens", Item::new, new Item.Properties().stacksTo(16).component(BellumDataComponents.SHADER_EFFECT, Identifier.withDefaultNamespace("creeper")));
    public static final Item BLURRY_LENS = register("blurry_lens", Item::new, new Item.Properties().stacksTo(16).component(BellumDataComponents.SHADER_EFFECT, Identifier.withDefaultNamespace("blur")));

    public static Item register(String id, Function<Item.Properties, Item> itemFactory, Item.Properties settings) {
        EItemRegistry registry = new EItemRegistry(Bellum.MOD_ID);
        return registry.registerItem(id, itemFactory, settings);
    }

    public static void load() {}
}
