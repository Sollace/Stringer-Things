package com.sollace.stringerthings.datagen;

import java.util.concurrent.CompletableFuture;

import com.sollace.stringerthings.SSItems;
import com.sollace.stringerthings.StringerThings;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Recipe;

class Recipes extends FabricRecipeProvider {
    public Recipes(FabricPackOutput output, CompletableFuture<Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(Provider registries, BootstrapContext<Recipe<?>> recipes, BootstrapContext<Advancement> advancements) {
        return new RecipesProvider(recipes, advancements);
    }

    static class RecipesProvider extends RecipeProvider {
        protected RecipesProvider(BootstrapContext<Recipe<?>> recipeOutput, BootstrapContext<Advancement> advancementOutput) {
            super(recipeOutput, advancementOutput);
        }

        @Override
        public void buildRecipes() {
            shaped(RecipeCategory.TOOLS, SSItems.STRING_AXE)
                .define('#', Items.STICK)
                .define('X', Items.STRING)
                .pattern("XX")
                .pattern("X#")
                .pattern(" #")
                .unlockedBy("has_stick", has(Items.STRING))
                .save(output);
            shaped(RecipeCategory.TOOLS, SSItems.STRING_HOE)
                .define('#', Items.STICK)
                .define('X', Items.STRING)
                .pattern("XX")
                .pattern(" #")
                .pattern(" #")
                .unlockedBy("has_stick", has(Items.STRING))
                .save(output);
            shaped(RecipeCategory.TOOLS, SSItems.STRING_PICKAXE)
                .define('#', Items.STICK)
                .define('X', Items.STRING)
                .pattern("XXX")
                .pattern(" # ")
                .pattern(" # ")
                .unlockedBy("has_stick", has(Items.STRING))
                .save(output);
            shaped(RecipeCategory.TOOLS, SSItems.STRING_SHOVEL)
                .define('#', Items.STICK)
                .define('X', Items.STRING)
                .pattern("X")
                .pattern("#")
                .pattern("#")
                .unlockedBy("has_stick", has(Items.STRING))
                .save(output);
            shaped(RecipeCategory.COMBAT, SSItems.STRING_SWORD)
                .define('#', Items.STICK)
                .define('X', Items.STRING)
                .pattern("X")
                .pattern("X")
                .pattern("#")
                .unlockedBy("has_stick", has(Items.STRING))
                .save(output);
            shaped(RecipeCategory.TOOLS, SSItems.STRING_SPEAR)
                .define('#', Items.STICK)
                .define('X', Items.STRING)
                .pattern("  X")
                .pattern(" # ")
                .pattern("#  ")
                .unlockedBy("has_stick", has(Items.STRING))
                .save(output);
            shaped(RecipeCategory.COMBAT, SSItems.STRING_MACE)
                .define('#', Items.BREEZE_ROD)
                .define('X', Items.STRING)
                .pattern("X")
                .pattern("#")
                .unlockedBy("has_stick", has(Items.STRING))
                .save(output);
            shaped(RecipeCategory.COMBAT, SSItems.STRING_BOOTS)
                .define('X', Items.STRING)
                .pattern("X X")
                .pattern("X X")
                .unlockedBy("has_string", has(Items.STRING))
                .save(this.output);
            shapeless(RecipeCategory.MISC, Items.STRING, 4)
                .requires(ItemTags.WOOL)
                .unlockedBy("has_wool", has(ItemTags.WOOL))
                .save(output, key("wool_to_string"));
            shapeless(RecipeCategory.MISC, Items.STRING, 2)
                .requires(ItemTags.WOOL_SLABS)
                .unlockedBy("has_wool", has(ItemTags.WOOL_SLABS))
                .save(output, key("wool_slabs_to_string"));
            shapeless(RecipeCategory.MISC, Items.STRING, 3)
                .requires(ItemTags.WOOL_STAIRS)
                .unlockedBy("has_wool", has(ItemTags.WOOL_STAIRS))
                .save(output, key("wool_stairs_to_string"));
        }

    }

    static ResourceKey<Recipe<?>> key(String name) {
        return ResourceKey.create(Registries.RECIPE, StringerThings.id(name));
    }
}
