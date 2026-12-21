package com.sanechek.infiniteupgrades.ability;

import com.sanechek.infiniteupgrades.registry.ModItems;
import net.minecraft.item.Item;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;

import java.util.HashMap;
import java.util.Map;

public final class AbilityManager {

    private static final Map<Item, UpgradeAbility> ABILITIES = new HashMap<>();

    private static final ThreadLocal<Boolean> PROCESSING =
            ThreadLocal.withInitial(() -> false);

    private AbilityManager() {
    }

    public static void registerDefaults() {
        ABILITIES.clear();

        ABILITIES.put(
                ModItems.TRIPLE_PICK,
                new TripleMiningAbility()
        );

        ABILITIES.put(
                ModItems.VEIN_RIPPER,
                new VeinMiningAbility()
        );
    }

    public static void handleBlockBreak(
            ServerWorld world,
            ServerPlayerEntity player,
            BlockPos pos,
            BlockState state
    ) {
        if (PROCESSING.get()) {
            return;
        }

        Item heldItem = player.getMainHandStack().getItem();

        UpgradeAbility ability = ABILITIES.get(heldItem);

        if (ability == null) {
            return;
        }

        PROCESSING.set(true);

        try {
            ability.onBlockBroken(
                    world,
                    player,
                    pos,
                    state
            );
        } finally {
            PROCESSING.set(false);
        }
    }
}
