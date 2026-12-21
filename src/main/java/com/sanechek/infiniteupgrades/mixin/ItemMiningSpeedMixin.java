package com.sanechek.infiniteupgrades.mixin;

import com.sanechek.infiniteupgrades.upgrade.UpgradeableItems;
import com.sanechek.infiniteupgrades.upgrade.UpgradeLevel;
import com.sanechek.infiniteupgrades.upgrade.UpgradeStats;
import net.minecraft.block.BlockState;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Item.class)
public abstract class ItemMiningSpeedMixin {

    @Inject(
            method = "getMiningSpeed",
            at = @At("RETURN"),
            cancellable = true
    )
    private void infiniteUpgrades$increaseMiningSpeed(
            ItemStack stack,
            BlockState state,
            CallbackInfoReturnable<Float> cir
    ) {
        if (!UpgradeableItems.isMiningTool(stack)) {
            return;
        }

        int level = UpgradeLevel.getLevel(stack);

        if (level <= 0) {
            return;
        }

        float multiplier =
                UpgradeStats.getMiningSpeedMultiplier(level);

        cir.setReturnValue(
                cir.getReturnValue() * multiplier
        );
    }
}
