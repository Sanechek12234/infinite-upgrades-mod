package com.sanechek.infiniteupgrades.command;

import com.mojang.brigadier.Command;
import com.sanechek.infiniteupgrades.dragon.DragonScaling;
import com.sanechek.infiniteupgrades.dragon.WorldUpgradeData;
import com.sanechek.infiniteupgrades.upgrade.UpgradeEntry;
import com.sanechek.infiniteupgrades.upgrade.UpgradeRegistry;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

public final class UpgradesCommand {

    private UpgradesCommand() {
    }

    public static void register() {
        CommandRegistrationCallback.EVENT.register(
                (dispatcher, registryAccess, environment) ->
                        dispatcher.register(
                                CommandManager.literal("upgrades")
                                        .executes(context -> execute(context.getSource()))
                        )
        );
    }

    private static int execute(ServerCommandSource source) {
        WorldUpgradeData data = WorldUpgradeData.get(
                source.getServer().getOverworld()
        );

        int total = data.getTotalUpgrades();

        int steps = DragonScaling.getScaledSteps(total);

        int healthBonus = steps * 10;

        int damageBonus = steps * 5;

        source.sendFeedback(
                () -> Text.literal("=== INFINITE UPGRADES ===")
                        .formatted(Formatting.GOLD),
                false
        );

        source.sendFeedback(
                () -> Text.literal("Доступные улучшения:")
                        .formatted(Formatting.YELLOW),
                false
        );

        for (UpgradeEntry entry : UpgradeRegistry.getEntries()) {
            source.sendFeedback(
                    () -> Text.literal(
                            entry.displayName()
                                    + " — "
                                    + entry.recipeDescription()
                    ).formatted(Formatting.GREEN),
                    false
            );

            source.sendFeedback(
                    () -> Text.literal(
                            "Способность: " + entry.abilityDescription()
                    ).formatted(Formatting.GRAY),
                    false
            );
        }

        source.sendFeedback(
                () -> Text.literal(
                        "Всего улучшений в мире: " + total
                ).formatted(Formatting.AQUA),
                false
        );

        source.sendFeedback(
                () -> Text.literal(
                        "Ступень усиления дракона: "
                                + steps + "/" + DragonScaling.MAX_STEPS
                ).formatted(Formatting.RED),
                false
        );

        source.sendFeedback(
                () -> Text.literal(
                        "Бонус к максимальному здоровью: +" + healthBonus + "%"
                ).formatted(Formatting.RED),
                false
        );

        source.sendFeedback(
                () -> Text.literal(
                        "Бонус к атрибуту урона: +" + damageBonus + "%"
                ).formatted(Formatting.RED),
                false
        );

        return Command.SINGLE_SUCCESS;
    }
}
