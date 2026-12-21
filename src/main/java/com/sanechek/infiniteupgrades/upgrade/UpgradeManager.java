package com.sanechek.infiniteupgrades.upgrade;

import com.sanechek.infiniteupgrades.dragon.WorldUpgradeData;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.world.World;
import net.minecraft.server.world.ServerWorld;

public final class UpgradeManager {

    private UpgradeManager() {
    }

    public static void registerCraft(
            World world,
            PlayerEntity player,
            String upgradeName
    ) {
        if (world.isClient()) {
            return;
        }

        if (!(world instanceof ServerWorld serverWorld)) {
            return;
        }

        ServerWorld overworld = serverWorld.getServer().getOverworld();

        WorldUpgradeData data = WorldUpgradeData.get(overworld);

        int total = data.incrementUpgrades();

        player.sendMessage(
                Text.literal(
                        "Улучшение создано: " + upgradeName
                                + "! Всего улучшений в мире: " + total
                ),
                false
        );
    }
}
