package net.enderboy500.bellum.content;

import net.enderboy500.bellum.Bellum;
import net.enderboy500.bellum.util.BellumDataComponents;
import net.enderboy500.enderlib.impl.item.component.EnderLibComponents;
import net.enderboy500.enderlib.impl.skins.ComponentItemSkin;
import net.enderboy500.enderlib.impl.skins.ItemSkin;
import net.minecraft.world.item.Item;

import java.util.Map;


public class BellumSkins {

    public static Item[] DAGGERS = {BellumItems.WOODEN_DAGGER, BellumItems.STONE_DAGGER,BellumItems.COPPER_DAGGER,BellumItems.IRON_DAGGER,BellumItems.GOLDEN_DAGGER,BellumItems.DIAMOND_DAGGER,BellumItems.NETHERITE_DAGGER};

    public static final ItemSkin MOTION_ICON = new ItemSkin(Bellum.id("motion_icon"), Bellum.id("motion_icon"), DAGGERS);
    public static final ItemSkin MOTION_ICON_2D = new ItemSkin(Bellum.id("motion_icon_2d"), Bellum.id("motion_icon_2d"), DAGGERS);

    public static final ItemSkin DUNGEONS_ANCHOR = new ComponentItemSkin(Bellum.id("dungeons_anchor"), Bellum.id("dungeons_anchor"), Map.of(BellumDataComponents.ANCHOR_CHAIN, Bellum.DUNGEONS_ANCHOR_CHAIN), BellumItems.ANCHOR);
    public static final ItemSkin ENCRUSTED_ANCHOR = new ComponentItemSkin(Bellum.id("encrusted_anchor"), Bellum.id("encrusted_anchor"), Map.of(BellumDataComponents.ANCHOR_CHAIN, Bellum.ENCRUSTED_ANCHOR_CHAIN), BellumItems.ANCHOR);

    public static final ItemSkin SOULFORK = new ComponentItemSkin(Bellum.id("soulfork"), Bellum.id("soulfork"), Map.of(BellumDataComponents.TRIDENT_TEXTURE, Bellum.SOULFORK_TEXTURE, EnderLibComponents.CUSTOM_RIPTIDE_TEXTURE, Bellum.id("textures/entity/soulfork_riptide.png")), BellumItems.HELLFORK);

    public static void loadAndRegister() {

    }
}
