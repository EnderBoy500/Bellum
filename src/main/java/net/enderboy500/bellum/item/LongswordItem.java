package net.enderboy500.bellum.item;

import net.enderboy500.bellum.Bellum;
import net.enderboy500.enderlib.api.util.EItemUtil;
import net.enderboy500.enderlib.impl.item.component.EnderLibComponents;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.dispenser.DispenseBehaviorIds;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.component.BlocksAttacks;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.phys.Vec3;

import java.util.List;
import java.util.Optional;

public class LongswordItem extends Item {
    public LongswordItem(ToolMaterial toolMaterial, Properties properties, float blockFactor) {
        super(toolMaterial.applySwordProperties(properties.component(EnderLibComponents.HAS_SWEEP_ATTACK, true).stacksTo(1)
                ,3, -2.6f).attributes(ItemAttributeModifiers.builder()
                .add(Attributes.ENTITY_INTERACTION_RANGE, new AttributeModifier(Bellum.id("extra_reach"), 0.8f, AttributeModifier.Operation.ADD_VALUE),
                        EquipmentSlotGroup.MAINHAND).add(
                        Attributes.ATTACK_DAMAGE,
                        new AttributeModifier(Item.BASE_ATTACK_DAMAGE_ID, 3.75 + toolMaterial.attackDamageBonus(), AttributeModifier.Operation.ADD_VALUE),
                        EquipmentSlotGroup.MAINHAND
                )
                .add(Attributes.ATTACK_SPEED, new AttributeModifier(Item.BASE_ATTACK_SPEED_ID, -2.8, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND).build()
        ).dispensed(DispenseBehaviorIds.EQUIPMENT).delayedComponent(DataComponents.BLOCKS_ATTACKS,
                (context) -> new BlocksAttacks(0.25F, 1.0F,
                        List.of(new BlocksAttacks.DamageReduction(90.0F, Optional.empty(), 0.0F, blockFactor)),
                        new BlocksAttacks.ItemDamageFunction(3.0F, 1.0F, blockFactor),
                        Optional.of(context.getOrThrow(DamageTypeTags.BYPASSES_SHIELD)), Optional.of(SoundEvents.SHIELD_BLOCK),
                        Optional.of(SoundEvents.SHIELD_BREAK))).component(DataComponents.BREAK_SOUND, SoundEvents.SHIELD_BREAK)
                        .component(EnderLibComponents.HOLD_WITH_BOTH_HANDS, true)
                );
    }



    public void dash(LivingEntity entity, ItemStack stack) {
        if (entity instanceof Player user && stack.is(this) && user.isUsingItem()
                && EItemUtil.hasEnchantment(stack, "dash")) {
            Vec3 lookRotation = user.getViewVector(1);
            int charge = Math.round(Bellum.getLevel(entity.level(), stack, Bellum.id("dash")) * 1.45f);
            double dashPower = charge * 0.55;
            Vec3 dashDirection = new Vec3(lookRotation.x * dashPower * 1.5, lookRotation.y * dashPower, lookRotation.z * dashPower  * 1.5);

            if (!user.getCooldowns().isOnCooldown(stack)) {
                user.getCooldowns().addCooldown(stack, 160);
                user.getFoodData().eat(-Math.round((float) charge * 1.8f), -Math.round((float) charge * 3));
                user.push(dashDirection.x, dashDirection.y, dashDirection.z);
                user.jumpFromGround();
                stack.hurtWithoutBreaking((int) Math.round(2.5 * charge * 1.5), user);
                user.getCooldowns().addCooldown(this.getDefaultInstance(), 300);
            }
        }
    }


}
