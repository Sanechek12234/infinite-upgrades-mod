package com.sanechek.infiniteupgrades.ability;

import com.sanechek.infiniteupgrades.config.UpgradeConfig;
import com.sanechek.infiniteupgrades.upgrade.UpgradeableItems;
import com.sanechek.infiniteupgrades.upgrade.UpgradeLevel;
import net.minecraft.block.BlockState;
import net.minecraft.entity.ItemEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

import java.util.Map;

public final class AbilityManager {

    private static final ThreadLocal<Boolean> PROCESSING =
            ThreadLocal.withInitial(() -> false);

    private static final TripleMiningAbility TRIPLE_MINING =
            new TripleMiningAbility();

    private static final VeinMiningAbility VEIN_MINING =
            new VeinMiningAbility();

    private static final Map<Item, Item> SMELT_RESULTS = Map.of(
            Items.RAW_IRON, Items.IRON_INGOT,
            Items.RAW_GOLD, Items.GOLD_INGOT,
            Items.RAW_COPPER, Items.COPPER_INGOT
    );

    private AbilityManager() {
    }

    public static void registerDefaults() {
        PROCESSING.remove();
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

        ItemStack tool = player.getMainHandStack();

        if (!UpgradeableItems.isMiningTool(tool)) {
            return;
        }

        int level = UpgradeLevel.getLevel(tool);

        if (level <= 0) {
            return;
        }

        PROCESSING.set(true);

        try {
            if (UpgradeableItems.isPickaxe(tool)) {

                if (level >= UpgradeConfig.getTripleMiningLevel()) {
                    TRIPLE_MINING.onBlockBroken(
                            world, player, pos, state
                    );
                }

                if (level >= UpgradeConfig.getVeinMiningLevel()) {
                    VEIN_MINING.onBlockBroken(
                            world, player, pos, state
                    );
                }
            }

            if (level >= UpgradeConfig.getAutoSmeltLevel()) {
                autoSmeltNearbyDrops(world, pos);
            }

            if (level >= UpgradeConfig.getMagnetLevel()) {
                attractNearbyItems(world, player);
            }

        } finally {
            PROCESSING.set(false);
        }
    }

    private static void autoSmeltNearbyDrops(
            ServerWorld world,
            BlockPos pos
    ) {
        Box box = new Box(
                pos.getX() - 1,
                pos.getY() - 1,
                pos.getZ() - 1,
                pos.getX() + 2,
                pos.getY() + 2,
                pos.getZ() + 2
        );

        for (ItemEntity entity : world.getEntitiesByClass(
                ItemEntity.class,
                box,
                item -> !item.isRemoved()
        )) {
            ItemStack stack = entity.getStack();

            Item result = SMELT_RESULTS.get(stack.getItem());

            if (result == null) {
                continue;
            }

            entity.setStack(
                    new ItemStack(result, stack.getCount())
            );
        }
    }

    private static void attractNearbyItems(
            ServerWorld world,
            ServerPlayerEntity player
    ) {
        double radius = 8.0;

        Box box = new Box(
                player.getX() - radius,
                player.getY() - radius,
                player.getZ() - radius,
                player.getX() + radius,
                player.getY() + radius,
                player.getZ() + radius
        );

        Vec3d target = player.getPos().add(0.0, 0.6, 0.0);

        for (ItemEntity item : world.getEntitiesByClass(
                ItemEntity.class,
                box,
                entity -> !entity.isRemoved()
        )) {
            Vec3d direction = target.subtract(item.getPos());

            if (direction.lengthSquared() < 0.04) {
                continue;
            }

            item.setVelocity(
                    direction.normalize().multiply(0.25)
            );
        }
    }
}
