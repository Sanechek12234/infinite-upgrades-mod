package com.sanechek.infiniteupgrades.config;

import com.sanechek.infiniteupgrades.InfiniteUpgrades;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public final class UpgradeConfig {

    private static final Path CONFIG_PATH =
            FabricLoader.getInstance()
                    .getConfigDir()
                    .resolve("infinite-upgrades.properties");

    private static int maxUpgradeLevel = 1000;
    private static int dragonMaxSteps = 50;
    private static int maxVeinBlocks = 64;

    private static int tripleMiningLevel = 3;
    private static int veinMiningLevel = 10;
    private static int autoSmeltLevel = 15;
    private static int magnetLevel = 20;

    private static double dragonHealthPerStep = 0.10;
    private static double dragonDamagePerStep = 0.05;

    private static double miningSpeedPerLevel = 0.02;
    private static double maxMiningSpeedBonus = 1.0;

    private static double durabilityPerLevel = 0.01;
    private static double maxDurabilityBonus = 1.0;

    private UpgradeConfig() {
    }

    public static void load() {
        Properties properties = new Properties();

        try {
            Files.createDirectories(CONFIG_PATH.getParent());

            if (!Files.exists(CONFIG_PATH)) {
                writeDefaults();
            }

            try (Reader reader = Files.newBufferedReader(CONFIG_PATH)) {
                properties.load(reader);
            }

            maxUpgradeLevel = readInt(
                    properties, "max_upgrade_level", 1000, 1, 1_000_000
            );

            dragonMaxSteps = readInt(
                    properties, "dragon_max_steps", 50, 0, 500
            );

            maxVeinBlocks = readInt(
                    properties, "max_vein_blocks", 64, 1, 256
            );

            tripleMiningLevel = readInt(
                    properties, "triple_mining_level", 3, 1, 1_000_000
            );

            veinMiningLevel = readInt(
                    properties, "vein_mining_level", 10, 1, 1_000_000
            );

            autoSmeltLevel = readInt(
                    properties, "auto_smelt_level", 15, 1, 1_000_000
            );

            magnetLevel = readInt(
                    properties, "magnet_level", 20, 1, 1_000_000
            );

            dragonHealthPerStep = readDouble(
                    properties, "dragon_health_per_step", 0.10, 0.0, 0.25
            );

            dragonDamagePerStep = readDouble(
                    properties, "dragon_damage_per_step", 0.05, 0.0, 0.10
            );

            miningSpeedPerLevel = readDouble(
                    properties, "mining_speed_per_level", 0.02, 0.0, 0.10
            );

            maxMiningSpeedBonus = readDouble(
                    properties, "max_mining_speed_bonus", 1.0, 0.0, 3.0
            );

            durabilityPerLevel = readDouble(
                    properties, "durability_per_level", 0.01, 0.0, 0.10
            );

            maxDurabilityBonus = readDouble(
                    properties, "max_durability_bonus", 1.0, 0.0, 3.0
            );

            InfiniteUpgrades.LOGGER.info(
                    "Loaded Infinite Upgrades configuration"
            );

        } catch (Exception exception) {
            InfiniteUpgrades.LOGGER.error(
                    "Could not load upgrade configuration. Using defaults.",
                    exception
            );
        }
    }

    private static void writeDefaults() throws IOException {
        Properties defaults = new Properties();

        defaults.setProperty("max_upgrade_level", "1000");
        defaults.setProperty("dragon_max_steps", "50");
        defaults.setProperty("max_vein_blocks", "64");

        defaults.setProperty("triple_mining_level", "3");
        defaults.setProperty("vein_mining_level", "10");
        defaults.setProperty("auto_smelt_level", "15");
        defaults.setProperty("magnet_level", "20");

        defaults.setProperty("dragon_health_per_step", "0.10");
        defaults.setProperty("dragon_damage_per_step", "0.05");

        defaults.setProperty("mining_speed_per_level", "0.02");
        defaults.setProperty("max_mining_speed_bonus", "1.0");

        defaults.setProperty("durability_per_level", "0.01");
        defaults.setProperty("max_durability_bonus", "1.0");

        try (Writer writer = Files.newBufferedWriter(CONFIG_PATH)) {
            defaults.store(
                    writer,
                    "Infinite Upgrades configuration"
            );
        }
    }

    private static int readInt(
            Properties properties,
            String key,
            int fallback,
            int min,
            int max
    ) {
        try {
            int value = Integer.parseInt(
                    properties.getProperty(key, String.valueOf(fallback))
            );

            return Math.max(min, Math.min(max, value));

        } catch (NumberFormatException exception) {
            return fallback;
        }
    }

    private static double readDouble(
            Properties properties,
            String key,
            double fallback,
            double min,
            double max
    ) {
        try {
            double value = Double.parseDouble(
                    properties.getProperty(key, String.valueOf(fallback))
            );

            if (!Double.isFinite(value)) {
                return fallback;
            }

            return Math.max(min, Math.min(max, value));

        } catch (NumberFormatException exception) {
            return fallback;
        }
    }

    public static int getMaxUpgradeLevel() {
        return maxUpgradeLevel;
    }

    public static int getDragonMaxSteps() {
        return dragonMaxSteps;
    }

    public static int getMaxVeinBlocks() {
        return maxVeinBlocks;
    }

    public static int getTripleMiningLevel() {
        return tripleMiningLevel;
    }

    public static int getVeinMiningLevel() {
        return veinMiningLevel;
    }

    public static int getAutoSmeltLevel() {
        return autoSmeltLevel;
    }

    public static int getMagnetLevel() {
        return magnetLevel;
    }

    public static double getDragonHealthPerStep() {
        return dragonHealthPerStep;
    }

    public static double getDragonDamagePerStep() {
        return dragonDamagePerStep;
    }

    public static double getMiningSpeedPerLevel() {
        return miningSpeedPerLevel;
    }

    public static double getMaxMiningSpeedBonus() {
        return maxMiningSpeedBonus;
    }

    public static double getDurabilityPerLevel() {
        return durabilityPerLevel;
    }

    public static double getMaxDurabilityBonus() {
        return maxDurabilityBonus;
    }
}
