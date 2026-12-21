package com.sanechek.infiniteupgrades.registry;

import com.sanechek.infiniteupgrades.InfiniteUpgrades;
import com.sanechek.infiniteupgrades.upgrade.UpgradeRecipe;
import net.minecraft.recipe.RecipeSerializer;
import net.minecraft.recipe.SpecialRecipeSerializer;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public final class ModRecipes {

    public static final RecipeSerializer<UpgradeRecipe> UPGRADE_SERIALIZER =
            Registry.register(
                    Registries.RECIPE_SERIALIZER,
                    Identifier.of(InfiniteUpgrades.MOD_ID, "upgrade"),
                    new SpecialRecipeSerializer<>(UpgradeRecipe::new)
            );

    private ModRecipes() {
    }

    public static void register() {
        InfiniteUpgrades.LOGGER.info("Registering Infinite Upgrades recipes");
    }
}
