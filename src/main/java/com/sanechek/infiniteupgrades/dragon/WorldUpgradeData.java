package com.sanechek.infiniteupgrades.dragon;

import net.minecraft.datafixer.DataFixTypes;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.world.PersistentState;

public class WorldUpgradeData extends PersistentState {

    private static final String DATA_ID = "infinite_upgrades_world";

    private static final String COUNT_KEY = "total_upgrades";

    private static final PersistentState.Type<WorldUpgradeData> TYPE =
            new PersistentState.Type<>(
                    WorldUpgradeData::new,
                    WorldUpgradeData::fromNbt,
                    DataFixTypes.SAVED_DATA_COMMAND_STORAGE
            );

    private int totalUpgrades = 0;

    public WorldUpgradeData() {
    }

    public static WorldUpgradeData get(ServerWorld world) {
        return world.getPersistentStateManager().getOrCreate(
                TYPE,
                DATA_ID
        );
    }

    public int getTotalUpgrades() {
        return totalUpgrades;
    }

    public int incrementUpgrades() {
        if (totalUpgrades < Integer.MAX_VALUE) {
            totalUpgrades++;
        }

        markDirty();

        return totalUpgrades;
    }

    private static WorldUpgradeData fromNbt(
            NbtCompound nbt,
            RegistryWrapper.WrapperLookup registryLookup
    ) {
        WorldUpgradeData data = new WorldUpgradeData();

        data.totalUpgrades = Math.max(
                0,
                nbt.getInt(COUNT_KEY)
        );

        return data;
    }

    @Override
    public NbtCompound writeNbt(
            NbtCompound nbt,
            RegistryWrapper.WrapperLookup registryLookup
    ) {
        nbt.putInt(COUNT_KEY, totalUpgrades);

        return nbt;
    }
}
