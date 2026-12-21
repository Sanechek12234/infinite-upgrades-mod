package com.sanechek.infiniteupgrades.upgrade;

import com.sanechek.infiniteupgrades.component.ModComponents;
import com.sanechek.infiniteupgrades.dragon.WorldUpgradeData;
import net.minecraft.item.ItemStack;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;

public final class UpgradeManager {

    private UpgradeManager() {
    }

    public static void onUpgradeCrafted(
            ServerPlayerEntity player,
            ItemStack craftedStack
    ) {
        if (player.getWorld().isClient()) {
            return;
        }

        if (!UpgradeableItems.isUpgradeable(craftedStack)) {
            return;
        }

        if (!craftedStack.contains(ModComponents.UPGRADE_LEVEL)) {
            return;
        }

        if (!(player.getWorld() instanceof ServerWorld world)) {
            return;
        }

        ServerWorld overworld = world.getServer().getOverworld();

        WorldUpgradeData data = WorldUpgradeData.get(overworld);

        int total = data.incrementUpgrades();

        player.sendMessage(
                Text.translatable(
                        "message.infinite_upgrades.crafted",
                        craftedStack.getName(),
                        total
                ),
                false
        );
    }
}
