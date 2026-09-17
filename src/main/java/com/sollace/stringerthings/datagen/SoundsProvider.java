package com.sollace.stringerthings.datagen;

import java.util.concurrent.CompletableFuture;

import com.sollace.stringerthings.SSSounds;

import net.fabricmc.fabric.api.client.datagen.v1.builder.SoundTypeBuilder;
import net.fabricmc.fabric.api.client.datagen.v1.builder.SoundTypeBuilder.RegistrationBuilder;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricSoundsProvider;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;

class SoundsProvider extends FabricSoundsProvider {
    public SoundsProvider(PackOutput output, CompletableFuture<Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    public String getName() {
        return "Sounds";
    }

    @Override
    protected void configure(Provider registryLookup, SoundExporter exporter) {
        exporter.add(SSSounds.ITEM_ARMOR_EQUIP_STRING, SoundTypeBuilder.of()
                .subtitle("subtitles.item.armor.equip_string")
                .sound(RegistrationBuilder.ofFile(Identifier.withDefaultNamespace("block/cobweb/step")), 6));
    }
}
