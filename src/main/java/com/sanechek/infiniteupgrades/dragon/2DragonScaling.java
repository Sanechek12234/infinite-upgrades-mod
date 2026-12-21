package com.sanechek.infiniteupgrades.dragon;

import com.sanechek.infiniteupgrades.InfiniteUpgrades;
import com.sanechek.infiniteupgrades.config.UpgradeConfig;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.boss.dragon.EnderDragonEntity;
import net.minecraft.util.Identifier;

public final class DragonScaling {

    public static final int MAX_STEPS = 50;

    private static final Identifier HEALTH_MODIFIER_ID =
            Identifier.of(
                    InfiniteUpgrades.MOD_ID,
                    "dragon_health_scaling"
            );

    private static final Identifier DAMAGE_MODIFIER_ID =
            Identifier.of(
                    InfiniteUpgrades.MOD_ID,
                    "dragon_damage_scaling"
            );

    private DragonScaling() {
    }

    public static int getScaledSteps(int totalUpgrades) {
        return Math.min(
                Math.max(totalUpgrades, 0),
                UpgradeConfig.getDragonMaxSteps()
        );
    }

    public static void apply(
            EnderDragonEntity dragon,
            int totalUpgrades
    ) {
        EntityAttributeInstance healthAttribute =
                dragon.getAttributeInstance(
                        EntityAttributes.GENERIC_MAX_HEALTH
                );

        EntityAttributeInstance damageAttribute =
                dragon.getAttributeInstance(
                        EntityAttributes.GENERIC_ATTACK_DAMAGE
                );

        if (healthAttribute == null || damageAttribute == null) {
            return;
        }

        float oldMaxHealth = dragon.getMaxHealth();
        float oldHealth = dragon.getHealth();

        float healthPercentage = oldMaxHealth > 0.0F
                ? oldHealth / oldMaxHealth
                : 1.0F;

        int steps = getScaledSteps(totalUpgrades);

        double healthBonus = Math.min(
                steps * UpgradeConfig.getDragonHealthPerStep(),
                5.0
        );

        double damageBonus = Math.min(
                steps * UpgradeConfig.getDragonDamagePerStep(),
                2.5
        );

        healthAttribute.overwritePersistentModifier(
                new EntityAttributeModifier(
                        HEALTH_MODIFIER_ID,
                        healthBonus,
                        EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                )
        );

        damageAttribute.overwritePersistentModifier(
                new EntityAttributeModifier(
                        DAMAGE_MODIFIER_ID,
                        damageBonus,
                        EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                )
        );

        float newMaxHealth = dragon.getMaxHealth();

        float newHealth = Math.max(
                1.0F,
                Math.min(
                        newMaxHealth,
                        newMaxHealth * healthPercentage
                )
        );

        dragon.setHealth(newHealth);
    }
}
