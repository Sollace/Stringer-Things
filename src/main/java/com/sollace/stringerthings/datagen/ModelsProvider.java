package com.sollace.stringerthings.datagen;

import java.util.List;

import com.sollace.stringerthings.SSItems;

import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ModelTemplates;

class ModelsProvider extends FabricModelProvider {
    public ModelsProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {

    }

    @Override
    public void generateItemModels(ItemModelGenerators generator) {
        List.of(SSItems.STRING_AXE, SSItems.STRING_HOE, SSItems.STRING_PICKAXE, SSItems.STRING_SHOVEL, SSItems.STRING_SWORD).forEach(item -> {
            generator.generateFlatItem(item, ModelTemplates.FLAT_HANDHELD_ITEM);
        });
        generator.generateSpear(SSItems.STRING_SPEAR);
        generator.generateFlatItem(SSItems.STRING_BOOTS, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(SSItems.STRING_MACE, ModelTemplates.FLAT_HANDHELD_MACE_ITEM);
    }

}
