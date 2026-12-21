package com.sanechek.infiniteupgrades.upgrade;

import com.sanechek.infiniteupgrades.config.UpgradeConfig;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.recipe.input.CraftingRecipeInput;

public final class UpgradeRegistry {

    private UpgradeRegistry() {
    }

    public static void registerDefaults() {
        // Новые тиры регистрируются через общую систему уровней.
    }

    public static ItemStack createResult(CraftingRecipeInput input) {

        if (input.getSize() != 9) {
            return ItemStack.EMPTY;
        }

        ItemStack center = input.getStackInSlot(4);

        if (center.isEmpty()) {
            return ItemStack.EMPTY;
        }

        if (!UpgradeableItems.isUpgradeable(center)) {
            return ItemStack.EMPTY;
        }

        int currentLevel = UpgradeLevel.getLevel(center);

        if (currentLevel >= UpgradeConfig.getMaxUpgradeLevel()) {
            return ItemStack.EMPTY;
        }

        Item requiredMaterial =
                UpgradeCosts.getRequiredMaterial(currentLevel);

        // Проверяем восемь ячеек вокруг центральной.
        for (int slot = 0; slot < 9; slot++) {

            if (slot == 4) {
                continue;
            }

            ItemStack ingredient = input.getStackInSlot(slot);

            if (ingredient.isEmpty()) {
                return ItemStack.EMPTY;
            }

            if (ingredient.getItem() != requiredMaterial) {
                return ItemStack.EMPTY;
            }
        }

        // Сохраняем исходный предмет и его компоненты.
        ItemStack result = center.copy();

        result.setCount(1);

        UpgradeStats.apply(
                result,
                currentLevel + 1
        );

        return result;
    }

    public static boolean matches(CraftingRecipeInput input) {
        return !createResult(input).isEmpty();
    }
}
