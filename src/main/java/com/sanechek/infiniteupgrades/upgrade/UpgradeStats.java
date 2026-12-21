package com.sanechek.infiniteupgrades.upgrade;

import com.sanechek.infiniteupgrades.InfiniteUpgrades;
import com.sanechek.infiniteupgrades.config.UpgradeConfig;
import com.sanechek.infiniteupgrades.component.ModComponents;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.AttributeModifierSlot;
import net.minecraft.component.type.AttributeModifiersComponent;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.ElytraItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ShieldItem;
import net.minecraft.util.Identifier;

public final class UpgradeStats {

    private UpgradeStats() {
    }

    public static void apply(ItemStack stack, int requestedLevel) {

        if (!UpgradeableItems.isUpgradeable(stack)) {
            return;
        }

        int level = UpgradeLevel.clamp(requestedLevel);

        stack.set(
                ModComponents.UPGRADE_LEVEL,
                level
        );

        applyDurability(stack, level);
        applyAttributeBonuses(stack, level);
    }

    private static void applyDurability(
            ItemStack stack,
            int level
    ) {
        int baseMaxDamage = stack.getItem()
                .getComponents()
                .getOrDefault(DataComponentTypes.MAX_DAMAGE, 0);

        if (baseMaxDamage <= 0) {
            return;
        }

        int previousMax = stack.getMaxDamage();
        int previousDamage = stack.getDamage();

        double bonus = Math.min(
                level * UpgradeConfig.getDurabilityPerLevel(),
                UpgradeConfig.getMaxDurabilityBonus()
        );

        int newMax = Math.max(
                baseMaxDamage,
                (int) Math.round(baseMaxDamage * (1.0 + bonus))
        );

        int newDamage = 0;

        if (previousMax > 0) {
            newDamage = Math.min(
                    newMax - 1,
                    Math.round(
                            (float) previousDamage * newMax / previousMax
                    )
            );
        }

        stack.set(DataComponentTypes.MAX_DAMAGE, newMax);
        stack.set(DataComponentTypes.DAMAGE, newDamage);
    }

    private static void applyAttributeBonuses(
            ItemStack stack,
            int level
    ) {
        if (level <= 0) {
            return;
        }

        AttributeModifiersComponent modifiers = stack.getItem()
                .getComponents()
                .getOrDefault(
                        DataComponentTypes.ATTRIBUTE_MODIFIERS,
                        AttributeModifiersComponent.DEFAULT
                );

        boolean changed = false;

        if (stack.getItem() instanceof ArmorItem armor) {

            EquipmentSlot equipmentSlot = armor.getSlotType();

            AttributeModifierSlot slot =
                    AttributeModifierSlot.forEquipmentSlot(equipmentSlot);

            double armorBonus = Math.min(
                    level * 0.25,
                    8.0
            );

            double toughnessBonus = Math.min(
                    level * 0.05,
                    2.0
            );

            double knockbackBonus = Math.min(
                    (level / 10) * 0.02,
                    0.20
            );

            modifiers = modifiers.with(
                    EntityAttributes.GENERIC_ARMOR,
                    new EntityAttributeModifier(
                            Identifier.of(
                                    InfiniteUpgrades.MOD_ID,
                                    "upgrade_armor"
                            ),
                            armorBonus,
                            EntityAttributeModifier.Operation.ADD_VALUE
                    ),
                    slot
            );

            modifiers = modifiers.with(
                    EntityAttributes.GENERIC_ARMOR_TOUGHNESS,
                    new EntityAttributeModifier(
                            Identifier.of(
                                    InfiniteUpgrades.MOD_ID,
                                    "upgrade_toughness"
                            ),
                            toughnessBonus,
                            EntityAttributeModifier.Operation.ADD_VALUE
                    ),
                    slot
            );

            modifiers = modifiers.with(
                    EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE,
                    new EntityAttributeModifier(
                            Identifier.of(
                                    InfiniteUpgrades.MOD_ID,
                                    "upgrade_armor_knockback"
                            ),
                            knockbackBonus,
                            EntityAttributeModifier.Operation.ADD_VALUE
                    ),
                    slot
            );

            changed = true;
        }

        if (stack.getItem() instanceof ShieldItem) {

            double knockbackBonus = Math.min(
                    level * 0.002,
                    0.10
            );

            modifiers = modifiers.with(
                    EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE,
                    new EntityAttributeModifier(
                            Identifier.of(
                                    InfiniteUpgrades.MOD_ID,
                                    "upgrade_shield_knockback"
                            ),
                            knockbackBonus,
                            EntityAttributeModifier.Operation.ADD_VALUE
                    ),
                    AttributeModifierSlot.OFFHAND
            );

            changed = true;
        }

        if (stack.getItem() instanceof ElytraItem) {

            double movementBonus = Math.min(
                    level * 0.001,
                    0.05
            );

            modifiers = modifiers.with(
                    EntityAttributes.GENERIC_MOVEMENT_SPEED,
                    new EntityAttributeModifier(
                            Identifier.of(
                                    InfiniteUpgrades.MOD_ID,
                                    "upgrade_elytra_speed"
                            ),
                            movementBonus,
                            EntityAttributeModifier.Operation.ADD_VALUE
                    ),
                    AttributeModifierSlot.CHEST
            );

            changed = true;
        }

        if (changed) {
            stack.set(
                    DataComponentTypes.ATTRIBUTE_MODIFIERS,
                    modifiers
            );
        }
    }

    public static float getMiningSpeedMultiplier(int level) {

        double bonus = Math.min(
                level * UpgradeConfig.getMiningSpeedPerLevel(),
                UpgradeConfig.getMaxMiningSpeedBonus()
        );

        return (float) (1.0 + bonus);
    }
}
