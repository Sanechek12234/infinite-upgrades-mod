package com.sanechek.infiniteupgrades.component;

import com.mojang.serialization.Codec;
import com.sanechek.infiniteupgrades.InfiniteUpgrades;
import net.minecraft.component.ComponentType;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public final class ModComponents {

    public static final ComponentType<Integer> UPGRADE_LEVEL =
            Registry.register(
                    Registries.DATA_COMPONENT_TYPE,
                    Identifier.of(
                            InfiniteUpgrades.MOD_ID,
                            "upgrade_level"
                    ),
                    ComponentType.<Integer>builder()
                            .codec(Codec.INT)
                            .packetCodec(PacketCodecs.VAR_INT)
                            .build()
            );

    private ModComponents() {
    }

    public static void register() {
        InfiniteUpgrades.LOGGER.info(
                "Registered upgrade_level data component"
        );
    }
}
