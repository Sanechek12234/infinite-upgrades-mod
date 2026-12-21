package com.sanechek.infiniteupgrades.upgrade;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

import java.util.function.Predicate;

public record UpgradeEntry(
        String id,
        String displayName,
        Predicate<ItemStack> basePredicate,
        Item ingredient,
        Item output,
        String recipeDescription,
        String abilityDescription
) {
}
