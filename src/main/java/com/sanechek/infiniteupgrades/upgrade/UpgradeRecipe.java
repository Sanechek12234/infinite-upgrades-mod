package com.sanechek.infiniteupgrades.upgrade;

import com.sanechek.infiniteupgrades.registry.ModRecipes;
import net.minecraft.item.ItemStack;
import net.minecraft.recipe.RecipeSerializer;
import net.minecraft.recipe.SpecialCraftingRecipe;
import net.minecraft.recipe.book.CraftingRecipeCategory;
import net.minecraft.recipe.input.CraftingRecipeInput;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.world.World;

public class UpgradeRecipe extends SpecialCraftingRecipe {

    public UpgradeRecipe(CraftingRecipeCategory category) {
        super(category);
    }

    @Override
    public boolean matches(CraftingRecipeInput input, World world) {
        return UpgradeRegistry.findMatch(input) != null;
    }

    @Override
    public ItemStack craft(
            CraftingRecipeInput input,
            RegistryWrapper.WrapperLookup registriesLookup
    ) {
        UpgradeEntry entry = UpgradeRegistry.findMatch(input);

        if (entry == null) {
            return ItemStack.EMPTY;
        }

        return new ItemStack(entry.output());
    }

    @Override
    public boolean fits(int width, int height) {
        return width == 3 && height == 3;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return ModRecipes.UPGRADE_SERIALIZER;
    }

    @Override
    public boolean isIgnoredInRecipeBook() {
        return true;
    }
}
