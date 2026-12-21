package com.sanechek.infiniteupgrades.client;

import com.sanechek.infiniteupgrades.ability.UpgradeAbility;
import com.sanechek.infiniteupgrades.config.UpgradeConfig;
import com.sanechek.infiniteupgrades.upgrade.UpgradeableItems;
import com.sanechek.infiniteupgrades.upgrade.UpgradeLevel;
import com.sanechek.infiniteupgrades.upgrade.UpgradeStats;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

public class InfiniteUpgradesClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        ItemTooltipCallback.EVENT.register(
                (stack, context, type, lines) -> addUpgradeTooltip(stack, lines)
        );
    }

    private static void addUpgradeTooltip(
            ItemStack stack,
            java.util.List<Text> lines
    ) {
        if (!UpgradeableItems.isUpgradeable(stack)) {
            return;
        }

        int level = UpgradeLevel.getLevel(stack);

        if (level <= 0) {
            return;
        }

        double speedBonus = (
                UpgradeStats.getMiningSpeedMultiplier(level) - 1.0
        ) * 100.0;

        lines.add(
                Text.translatable(
                        "tooltip.infinite_upgrades.level",
                        level
                ).formatted(Formatting.GOLD)
        );

        lines.add(
                Text.translatable(
                        "tooltip.infinite_upgrades.durability",
                        Math.round(
                                Math.min(
                                        level * UpgradeConfig.getDurabilityPerLevel(),
                                        UpgradeConfig.getMaxDurabilityBonus()
                                ) * 100
                        )
                ).formatted(Formatting.GRAY)
        );

        if (UpgradeableItems.isMiningTool(stack)) {
            lines.add(
                    Text.translatable(
                            "tooltip.infinite_upgrades.mining_speed",
                            Math.round(speedBonus)
                    ).formatted(Formatting.GRAY)
            );
        }

        if (UpgradeableItems.isPickaxe(stack)) {

            if (level >= UpgradeConfig.getTripleMiningLevel()) {
                lines.add(
                        Text.translatable(
                                "tooltip.infinite_upgrades.perk_3x3"
                        ).formatted(Formatting.GREEN)
                );
            }

            if (level >= UpgradeConfig.getVeinMiningLevel()) {
                lines.add(
                        Text.translatable(
                                "tooltip.infinite_upgrades.perk_vein"
                        ).formatted(Formatting.GREEN)
                );
            }

            if (level >= UpgradeConfig.getAutoSmeltLevel()) {
                lines.add(
                        Text.translatable(
                                "tooltip.infinite_upgrades.perk_autosmelt"
                        ).formatted(Formatting.AQUA)
                );
            }

            if (level >= UpgradeConfig.getMagnetLevel()) {
                lines.add(
                        Text.translatable(
                                "tooltip.infinite_upgrades.perk_magnet"
                        ).formatted(Formatting.AQUA)
                );
            }
        }

        if (UpgradeableItems.isArmor(stack)) {
            lines.add(
                    Text.translatable(
                            "tooltip.infinite_upgrades.armor_bonus"
                    ).formatted(Formatting.GREEN)
            );
        }

        if (UpgradeableItems.isShield(stack)) {
            lines.add(
                    Text.translatable(
                            "tooltip.infinite_upgrades.shield_bonus"
                    ).formatted(Formatting.GREEN)
            );
        }

        if (UpgradeableItems.isElytra(stack)) {
            lines.add(
                    Text.translatable(
                            "tooltip.infinite_upgrades.elytra_bonus"
                    ).formatted(Formatting.GREEN)
            );
        }
    }
}
