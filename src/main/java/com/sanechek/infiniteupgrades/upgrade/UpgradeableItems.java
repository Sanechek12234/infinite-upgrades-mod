package com.sanechek.infiniteupgrades.upgrade;

import net.minecraft.item.ArmorItem;
import net.minecraft.item.ElytraItem;
import net.minecraft.item.HoeItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.PickaxeItem;
import net.minecraft.item.ShieldItem;
import net.minecraft.item.ShovelItem;

public final class UpgradeableItems {

    private UpgradeableItems() {
    }

    public static boolean isUpgradeable(ItemStack stack) {
        if (stack == null || stack.isEmpty()) {
            return false;
        }

        Item item = stack.getItem();

        return item instanceof PickaxeItem
                || item instanceof ShovelItem
                || item instanceof HoeItem
                || item instanceof ArmorItem
                || item instanceof ShieldItem
                || item instanceof ElytraItem;
    }

    public static boolean isMiningTool(ItemStack stack) {
        if (stack == null || stack.isEmpty()) {
            return false;
        }

        Item item = stack.getItem();

        return item instanceof PickaxeItem
                || item instanceof ShovelItem
                || item instanceof HoeItem;
    }

    public static boolean isPickaxe(ItemStack stack) {
        return !stack.isEmpty()
                && stack.getItem() instanceof PickaxeItem;
    }

    public static boolean isArmor(ItemStack stack) {
        return !stack.isEmpty()
                && stack.getItem() instanceof ArmorItem;
    }

    public static boolean isShield(ItemStack stack) {
        return !stack.isEmpty()
                && stack.getItem() instanceof ShieldItem;
    }

    public static boolean isElytra(ItemStack stack) {
        return !stack.isEmpty()
                && stack.getItem() instanceof ElytraItem;
    }
}
