package com.sollace.stringerthings.datagen;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;

public class Datagen implements DataGeneratorEntrypoint {
    @Override
    public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
        final var pack = fabricDataGenerator.createPack();
        pack.addProvider(ItemTagsProvider::new);
        pack.addProvider(Recipes::new);
        pack.addProvider(ModelsProvider::new);
        pack.addProvider(AdvancementsProvider::new);
        pack.addProvider(EquipmentAssetsProvider::new);
        pack.addProvider(SoundsProvider::new);
    }
}
