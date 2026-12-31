package net.enderboy500.bellum.item;

import net.enderboy500.enderlib.impl.item.component.EnderLibComponents;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;

public class BattleAxeItem extends Item {
    public BattleAxeItem(ToolMaterial toolMaterial, float f, float g, Item.Properties properties) {
        super(properties.component(EnderLibComponents.HAS_SWEEP_ATTACK, true).component(EnderLibComponents.HOLD_WITH_BOTH_HANDS, true).axe(toolMaterial, f, g));
    }
}
