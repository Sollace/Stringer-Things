package com.sollace.stringerthings.datagen;

import java.util.concurrent.CompletableFuture;

import com.sollace.stringerthings.SSItemIds;
import com.sollace.stringerthings.SSTags;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;

class ItemTagsProvider extends FabricTagsProvider.ItemTagsProvider {
    public ItemTagsProvider(FabricPackOutput output, CompletableFuture<Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @SuppressWarnings("unchecked")
    @Override
    protected void addTags(Provider registries) {
        tag(ItemTags.AXES).add(SSItemIds.STRING_AXE);
        tag(ItemTags.HOES).add(SSItemIds.STRING_HOE);
        tag(ItemTags.PICKAXES).add(SSItemIds.STRING_PICKAXE);
        tag(ItemTags.SHOVELS).add(SSItemIds.STRING_SHOVEL);
        tag(ItemTags.SPEARS).add(SSItemIds.STRING_SPEAR);
        tag(ItemTags.SWORDS).add(SSItemIds.STRING_SWORD);
        tag(ItemTags.FOOT_ARMOR).add(SSItemIds.STRING_BOOTS);
        tag(ConventionalItemTags.MELEE_WEAPON_TOOLS).add(SSItemIds.STRING_AXE, SSItemIds.STRING_SWORD);
        tag(SSTags.STRING_BOOTS).add(SSItemIds.STRING_BOOTS);
        tag(ConventionalItemTags.ARMORS).addTag(SSTags.STRING_BOOTS);
        tag(SSTags.STRING_REPAIR_INGREDIENT).add(item("string"));
        tag(SSTags.STRING_TOOLS).add(SSItemIds.STRING_AXE, SSItemIds.STRING_HOE, SSItemIds.STRING_PICKAXE, SSItemIds.STRING_SHOVEL, SSItemIds.STRING_SWORD, SSItemIds.STRING_SPEAR);
    }

    private static ResourceKey<Item> item(final String name) {
        return ResourceKey.create(Registries.ITEM, Identifier.withDefaultNamespace(name));
    }
}
