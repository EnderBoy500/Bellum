package net.enderboy500.bellum.item;

import net.enderboy500.enderlib.item.component.EnderLibComponents;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.ToolMaterial;

public class BattleAxeItem extends AxeItem {
    public BattleAxeItem(ToolMaterial toolMaterial, float f, float g, Properties properties) {
        super(toolMaterial, f, g, properties.component(EnderLibComponents.HAS_SWEEP_ATTACK, true).component(EnderLibComponents.HOLD_WITH_BOTH_HANDS, true));
    }
}
