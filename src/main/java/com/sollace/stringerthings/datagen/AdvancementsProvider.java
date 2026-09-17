package com.sollace.stringerthings.datagen;

import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

import com.sollace.stringerthings.SSItems;
import com.sollace.stringerthings.SSTags;
import com.sollace.stringerthings.StringerThings;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricAdvancementProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementType;
import net.minecraft.advancements.predicates.ItemPredicate;
import net.minecraft.advancements.triggers.InventoryChangeTrigger;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

class AdvancementsProvider extends FabricAdvancementProvider {
    public AdvancementsProvider(FabricPackOutput output, CompletableFuture<Provider> registryLookup) {
        super(output, registryLookup);
    }

    @Override
    public void generateAdvancement(Provider registryLookup, Consumer<AdvancementHolder> consumer) {
        consumer.accept(Advancement.Builder.recipeAdvancement()
                .parent(createPlaceholder(Identifier.withDefaultNamespace("adventure/root")))
                .display(SSItems.STRING_HOE,
                        Component.translatable("advancements.stringerthings.why.title"),
                        Component.translatable("advancements.stringerthings.why.description"),
                        AdvancementType.TASK,
                        true, false, true
                )
                .addCriterion("has_hoe", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(registryLookup.lookupOrThrow(Registries.ITEM), SSTags.STRING_TOOLS)))
                .build(StringerThings.id("adventure/why")));
    }
}
