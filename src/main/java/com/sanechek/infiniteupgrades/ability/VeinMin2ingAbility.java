package com.sanechek.infiniteupgrades.ability;

import com.sanechek.infiniteupgrades.config.UpgradeConfig;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Queue;
import java.util.Set;

public class VeinMiningAbility implements UpgradeAbility {

    @Override
    public void onBlockBroken(
            ServerWorld world,
            ServerPlayerEntity player,
            BlockPos origin,
            BlockState originalState
    ) {
        if (!originalState.isIn(BlockTags.PICKAXE_MINEABLE)) {
            return;
        }

        if (!isOre(originalState)) {
            return;
        }

        Block originalBlock = originalState.getBlock();

        Queue<BlockPos> queue = new ArrayDeque<>();
        Set<BlockPos> visited = new HashSet<>();

        queue.add(origin.toImmutable());
        visited.add(origin.toImmutable());

        int brokenBlocks = 0;
        int maxBlocks = UpgradeConfig.getMaxVeinBlocks();

        while (!queue.isEmpty() && brokenBlocks < maxBlocks) {

            BlockPos current = queue.poll();

            if (current == null) {
                break;
            }

            for (Direction direction : Direction.values()) {

                BlockPos next = current.offset(direction);

                if (!visited.add(next)) {
                    continue;
                }

                BlockState state = world.getBlockState(next);

                if (!state.isOf(originalBlock)) {
                    continue;
                }

                if (!isOre(state)) {
                    continue;
                }

                ItemStack tool = player.getMainHandStack();

                if (tool.isEmpty()) {
                    return;
                }

                boolean broken = world.breakBlock(
                        next,
                        true,
                        player
                );

                if (!broken) {
                    continue;
                }

                tool.damage(
                        1,
                        player,
                        EquipmentSlot.MAINHAND
                );

                brokenBlocks++;

                queue.add(next.toImmutable());

                if (brokenBlocks >= maxBlocks) {
                    return;
                }
            }
        }
    }

    private boolean isOre(BlockState state) {
        return state.isIn(BlockTags.COAL_ORES)
                || state.isIn(BlockTags.IRON_ORES)
                || state.isIn(BlockTags.COPPER_ORES)
                || state.isIn(BlockTags.GOLD_ORES)
                || state.isIn(BlockTags.REDSTONE_ORES)
                || state.isIn(BlockTags.LAPIS_ORES)
                || state.isIn(BlockTags.DIAMOND_ORES)
                || state.isIn(BlockTags.EMERALD_ORES)
                || state.isOf(Blocks.NETHER_QUARTZ_ORE)
                || state.isOf(Blocks.NETHER_GOLD_ORE);
    }
}
