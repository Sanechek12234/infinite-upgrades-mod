package com.sanechek.infiniteupgrades.upgrade;

import com.sanechek.infiniteupgrades.registry.ModItems;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.PickaxeItem;
import net.minecraft.recipe.input.CraftingRecipeInput;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public final class UpgradeRegistry {

    private static final List<UpgradeEntry> ENTRIES = new ArrayList<>();

    private static final Set<Item> VANILLA_PICKAXES = Set.of(
            Items.WOODEN_PICKAXE,
            Items.STONE_PICKAXE,
            Items.IRON_PICKAXE,
            Items.GOLDEN_PICKAXE,
            Items.DIAMOND_PICKAXE,
            Items.NETHERITE_PICKAXE
    );

    private UpgradeRegistry() {
    }

    public static void registerDefaults() {
        ENTRIES.clear();

        register(new UpgradeEntry(
                "triple_pick",
                "Triple Pick",
                stack -> VANILLA_PICKAXES.contains(stack.getItem())
                        && stack.getItem() instanceof PickaxeItem,
                Items.COBBLESTONE,
                ModItems.TRIPLE_PICK,
                "Любая ванильная кирка + 8 булыжника",
                "Разрушает область 3x3 перед игроком."
        ));

        register(new UpgradeEntry(
                "vein_ripper",
                "Vein Ripper",
                stack -> stack.isOf(ModItems.TRIPLE_PICK),
                Items.IRON_INGOT,
                ModItems.VEIN_RIPPER,
                "Triple Pick + 8 железных слитков",
                "Добывает до 64 соседних блоков той же руды."
        ));
    }

    public static void register(UpgradeEntry entry) {
        ENTRIES.add(entry);
    }

    public static List<UpgradeEntry> getEntries() {
        return List.copyOf(ENTRIES);
    }

    public static UpgradeEntry findMatch(CraftingRecipeInput input) {
        if (input.getSize() != 9) {
            return null;
        }

        ItemStack center = input.getStackInSlot(4);

        if (center.isEmpty()) {
            return null;
        }

        Item surroundingMaterial = null;

        for (int slot = 0; slot < 9; slot++) {
            if (slot == 4) {
                continue;
            }

            ItemStack stack = input.getStackInSlot(slot);

            if (stack.isEmpty()) {
                return null;
            }

            if (surroundingMaterial == null) {
                surroundingMaterial = stack.getItem();
            } else if (stack.getItem() != surroundingMaterial) {
                return null;
            }
        }

        if (surroundingMaterial == null) {
            return null;
        }

        for (UpgradeEntry entry : ENTRIES) {
            if (entry.ingredient() == surroundingMaterial
                    && entry.basePredicate().test(center)) {
                return entry;
            }
        }

        return null;
    }
}
