package com.sanechek.infiniteupgrades;

import com.sanechek.infiniteupgrades.ability.AbilityManager;
import com.sanechek.infiniteupgrades.command.UpgradesCommand;
import com.sanechek.infiniteupgrades.component.ModComponents;
import com.sanechek.infiniteupgrades.config.UpgradeConfig;
import com.sanechek.infiniteupgrades.dragon.DragonScaling;
import com.sanechek.infiniteupgrades.dragon.WorldUpgradeData;
import com.sanechek.infiniteupgrades.registry.ModItems;
import com.sanechek.infiniteupgrades.registry.ModRecipes;
import com.sanechek.infiniteupgrades.upgrade.UpgradeRegistry;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.minecraft.entity.boss.dragon.EnderDragonEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class InfiniteUpgrades implements ModInitializer {

    public static final String MOD_ID = "infinite_upgrades";

    public static final Logger LOGGER =
            LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Starting Infinite Upgrades...");

        ModComponents.register();

        UpgradeConfig.load();

        ModItems.register();

        ModRecipes.register();

        UpgradeRegistry.registerDefaults();

        AbilityManager.registerDefaults();

        registerBlockBreakEvents();

        registerDragonEvents();

        UpgradesCommand.register();

        LOGGER.info("Infinite Upgrades initialized!");
    }

    private void registerBlockBreakEvents() {
        PlayerBlockBreakEvents.AFTER.register(
                (world, player, pos, state, blockEntity) -> {
                    if (world instanceof ServerWorld serverWorld
                            && player instanceof ServerPlayerEntity serverPlayer) {

                        AbilityManager.handleBlockBreak(
                                serverWorld,
                                serverPlayer,
                                pos,
                                state
                        );
                    }
                }
        );
    }

    private void registerDragonEvents() {
        ServerEntityEvents.ENTITY_LOAD.register(
                (entity, world) -> {
                    if (entity instanceof EnderDragonEntity dragon) {

                        ServerWorld overworld =
                                world.getServer().getOverworld();

                        int totalUpgrades = WorldUpgradeData
                                .get(overworld)
                                .getTotalUpgrades();

                        DragonScaling.apply(
                                dragon,
                                totalUpgrades
                        );

                        LOGGER.info(
                                "Applied dragon scaling for {} upgrades",
                                totalUpgrades
                        );
                    }
                }
        );
    }
}
