package com.sanechek.infiniteupgrades.registry;

import com.sanechek.infiniteupgrades.InfiniteUpgrades;
import com.sanechek.infiniteupgrades.item.UpgradePickaxeItem;
import net.minecraft.item.Item;
import net.minecraft.item.ToolMaterials;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public final class ModItems {

    public static final UpgradePickaxeItem TRIPLE_PICK = Registry.register(
            Registries.ITEM,
            Identifier.of(InfiniteUpgrades.MOD_ID, "triple_pick"),
            new UpgradePickaxeItem(
                    ToolMaterials.DIAMOND,
                    new Item.Settings().maxCount(1),
                    "Triple Pick",
                    "tooltip.infinite_upgrades.triple_pick"
            )
    );

    public static final UpgradePickaxeItem VEIN_RIPPER = Registry.register(
            Registries.ITEM,
            Identifier.of(InfiniteUpgrades.MOD_ID, "vein_ripper"),
            new UpgradePickaxeItem(
                    ToolMaterials.NETHERITE,
                    new Item.Settings().maxCount(1),
                    "Vein Ripper",
                    "tooltip.infinite_upgrades.vein_ripper"
            )
    );

    private ModItems() {
    }

    public static void register() {
        InfiniteUpgrades.LOGGER.info("Registering Infinite Upgrades items");
    }
}
