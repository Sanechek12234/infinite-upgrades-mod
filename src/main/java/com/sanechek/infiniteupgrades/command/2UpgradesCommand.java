package com.sanechek.infiniteupgrades.command;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.Command;
import com.mojang.brigadier.context.CommandContext;
import com.sanechek.infiniteupgrades.config.UpgradeConfig;
import com.sanechek.infiniteupgrades.dragon.DragonScaling;
import com.sanechek.infiniteupgrades.dragon.WorldUpgradeData;
import com.sanechek.infiniteupgrades.upgrade.UpgradeCosts;
import com.sanechek.infiniteupgrades.upgrade.UpgradeableItems;
import com.sanechek.infiniteupgrades.upgrade.UpgradeStats;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.item.ItemStack;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.network.ServerPlayerEntity;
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

                                        .executes(context ->
                                                showInfo(context.getSource())
                                        )

                                        .then(
                                                CommandManager.literal("set")
                                                        .requires(source ->
                                                                source.hasPermissionLevel(2)
                                                        )
                                                        .then(
                                                                CommandManager.argument(
                                                                        "level",
                                                                        IntegerArgumentType.integer(
                                                                                0,
                                                                                UpgradeConfig.getMaxUpgradeLevel()
                                                                        )
                                                                ).executes(context ->
                                                                        setLevel(context)
                                                                )
                                                        )
                                        )
                        )
        );
    }

    private static int showInfo(ServerCommandSource source) {

        WorldUpgradeData data = WorldUpgradeData.get(
                source.getServer().getOverworld()
        );

        int total = data.getTotalUpgrades();

        int steps = DragonScaling.getScaledSteps(total);

        int healthBonus = (int) Math.round(
                steps * UpgradeConfig.getDragonHealthPerStep() * 100
        );

        int damageBonus = (int) Math.round(
                steps * UpgradeConfig.getDragonDamagePerStep() * 100
        );

        source.sendFeedback(
                () -> Text.translatable(
                        "command.infinite_upgrades.title"
                ).formatted(Formatting.GOLD),
                false
        );

        source.sendFeedback(
                () -> Text.translatable(
                        "command.infinite_upgrades.supported"
                ).formatted(Formatting.YELLOW),
                false
        );

        source.sendFeedback(
                () -> Text.translatable(
                        "command.infinite_upgrades.total",
                        total
                ).formatted(Formatting.AQUA),
                false
        );

        source.sendFeedback(
                () -> Text.translatable(
                        "command.infinite_upgrades.dragon_level",
                        steps,
                        UpgradeConfig.getDragonMaxSteps()
                ).formatted(Formatting.RED),
                false
        );

        source.sendFeedback(
                () -> Text.translatable(
                        "command.infinite_upgrades.dragon_health",
                        healthBonus
                ).formatted(Formatting.RED),
                false
        );

        source.sendFeedback(
                () -> Text.translatable(
                        "command.infinite_upgrades.dragon_damage",
                        damageBonus
                ).formatted(Formatting.RED),
                false
        );

        source.sendFeedback(
                () -> Text.translatable(
                        "command.infinite_upgrades.next_material",
                        Text.translatable(
                                UpgradeCosts.getRequiredMaterial(0)
                                        .getTranslationKey()
                        )
                ).formatted(Formatting.GRAY),
                false
        );

        return Command.SINGLE_SUCCESS;
    }

    private static int setLevel(
            CommandContext<ServerCommandSource> context
    ) {
        ServerCommandSource source = context.getSource();

        if (!(source.getEntity() instanceof ServerPlayerEntity player)) {
            source.sendError(
                    Text.translatable(
                            "command.infinite_upgrades.player_only"
                    )
            );

            return 0;
        }

        ItemStack stack = player.getMainHandStack();

        if (!UpgradeableItems.isUpgradeable(stack)) {
            source.sendError(
                    Text.translatable(
                            "command.infinite_upgrades.invalid_item"
                    )
            );

            return 0;
        }

        int level = IntegerArgumentType.getInteger(
                context,
                "level"
        );

        UpgradeStats.apply(stack, level);

        source.sendFeedback(
                () -> Text.translatable(
                        "command.infinite_upgrades.set_success",
                        level,
                        stack.getName()
                ).formatted(Formatting.GREEN),
                false
        );

        return Command.SINGLE_SUCCESS;
    }
}
