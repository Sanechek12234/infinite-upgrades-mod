package com.sanechek.infiniteupgrades.upgrade;

import net.minecraft.item.Item;
import net.minecraft.item.Items;

public final class UpgradeCosts {

    private UpgradeCosts() {
    }

    public static Item getRequiredMaterial(int currentLevel) {

        if (currentLevel <= 0) {
            return Items.COBBLESTONE;
        }

        if (currentLevel <= 4) {
            return Items.IRON_INGOT;
        }

        if (currentLevel <= 9) {
            return Items.GOLD_INGOT;
        }

        if (currentLevel <= 14) {
            return Items.DIAMOND;
        }

        return Items.NETHERITE_INGOT;
    }
}
