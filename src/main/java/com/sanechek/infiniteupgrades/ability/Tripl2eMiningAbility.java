package com.sanechek.infiniteupgrades.ability;

import net.minecraft.block.BlockState;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.registry.tag.BlockTags;

public class TripleMiningAbility implements UpgradeAbility {

    @Override
    public void onBlockBroken(
            ServerWorld world,
            ServerPlayerEntity player,
            BlockPos origin,
            BlockState originalState
    ) {
        if (!UpgradeableItemsCheck.isPickaxe(player.getMainHandStack())) {
            return;
        }

        if (!originalState.isIn(BlockTags.PICKAXE_MINEABLE)) {
            return;
        }

        Direction facing = player.getHorizontalFacing();

        int sideX = facing.getAxis() == Direction.Axis.Z ? 1 : 0;
        int sideZ = facing.getAxis() == Direction.Axis.X ? 1 : 0;

        for (int vertical = -1; vertical <= 1; vertical++) {
            for (int side = -1; side <= 1; side++) {

                if (vertical == 0 && side == 0) {
                    continue;
                }

                BlockPos target = origin.add(
                        sideX * side,
                        vertical,
                        sideZ * side
                );

                BlockState targetState = world.getBlockState(target);

                if (targetState.isAir()) {
                    continue;
                }

                if (!targetState.isIn(BlockTags.PICKAXE_MINEABLE)) {
                    continue;
                }

                ItemStack tool = player.getMainHandStack();

                if (tool.isEmpty()) {
                    return;
                }

                boolean broken = world.breakBlock(
                        target,
                        true,
                        player
                );

                if (broken) {
                    tool.damage(
                            1,
                            player,
                            EquipmentSlot.MAINHAND
                    );
                }
            }
        }
    }

    private static final class UpgradeableItemsCheck {

        private static boolean isPickaxe(ItemStack stack) {
            return stack.getItem() instanceof net.minecraft.item.PickaxeItem;
        }
    }
}
