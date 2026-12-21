package com.sanechek.infiniteupgrades.ability;

import net.minecraft.block.BlockState;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;

public interface UpgradeAbility {

    void onBlockBroken(
            ServerWorld world,
            ServerPlayerEntity player,
            BlockPos origin,
            BlockState originalState
    );
}
