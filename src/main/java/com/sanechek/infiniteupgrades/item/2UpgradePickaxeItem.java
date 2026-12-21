package com.sanechek.infiniteupgrades.item;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.PickaxeItem;
import net.minecraft.item.ToolMaterial;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

import java.util.List;

public class UpgradePickaxeItem extends PickaxeItem {

    private final String displayName;
    private final String tooltipKey;

    public UpgradePickaxeItem(
            ToolMaterial material,
            Item.Settings settings,
            String displayName,
            String tooltipKey
    ) {
        super(material, settings);

        this.displayName = displayName;
        this.tooltipKey = tooltipKey;
    }

    @Override
    public void appendTooltip(
            ItemStack stack,
            Item.TooltipContext context,
            List<Text> tooltip,
            TooltipType type
    ) {
        super.appendTooltip(stack, context, tooltip, type);

        tooltip.add(
                Text.translatable(tooltipKey)
                        .formatted(Formatting.GRAY)
        );
    }
}
