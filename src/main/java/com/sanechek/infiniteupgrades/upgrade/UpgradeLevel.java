package com.sanechek.infiniteupgrades.upgrade;

import com.sanechek.infiniteupgrades.component.ModComponents;
import com.sanechek.infiniteupgrades.registry.ModItems;
import net.minecraft.item.ItemStack;

public final class UpgradeLevel {

    private UpgradeLevel() {
    }

    public static int getLevel(ItemStack stack) {
        if (stack == null || stack.isEmpty()) {
            return 0;
        }

        // Новый Data Component имеет приоритет.
        if (stack.contains(ModComponents.UPGRADE_LEVEL)) {
            return clamp(
                    stack.getOrDefault(
                            ModComponents.UPGRADE_LEVEL,
                            0
                    )
            );
        }

        // Миграция старых предметов.
        if (stack.isOf(ModItems.TRIPLE_PICK)) {
            return 3;
        }

        if (stack.isOf(ModItems.VEIN_RIPPER)) {
            return 10;
        }

        return 0;
    }

    public static int clamp(int level) {
        return Math.max(
                0,
                Math.min(
                        level,
                        UpgradeConfig.getMaxUpgradeLevel()
                )
        );
    }
}
