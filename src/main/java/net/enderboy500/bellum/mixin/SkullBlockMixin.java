package net.enderboy500.bellum.mixin;

import net.enderboy500.bellum.Bellum;
import net.enderboy500.bellum.content.BellumExperimentalContent;
import net.enderboy500.bellum.content.BellumItems;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SkullBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(SkullBlock.class)
public class SkullBlockMixin extends Block {
    public SkullBlockMixin(Properties properties) {
        super(properties);
    }

    @Override
    protected InteractionResult useItemOn(ItemStack itemStack, BlockState blockState, Level level, BlockPos blockPos, Player player, InteractionHand interactionHand, BlockHitResult blockHitResult) {
        if (Bellum.experimentalEnabled) {
            if (interactionHand == InteractionHand.MAIN_HAND && itemStack.is(BellumExperimentalContent.LENS) && (blockState.is(Blocks.CREEPER_HEAD) || blockState.is(Blocks.CREEPER_WALL_HEAD))) {
                player.addItem(BellumExperimentalContent.CREEPER_LENS.getDefaultInstance());
                itemStack.consumeAndReturn(1, player);
                return InteractionResult.SUCCESS;
            }
        }
        return InteractionResult.PASS;
    }
}
