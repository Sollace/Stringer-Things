package com.sollace.stringerthings;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

public interface SSItemIds {
    ResourceKey<Item> STRING_SWORD = id("string_sword");
    ResourceKey<Item> STRING_SHOVEL = id("string_shovel");
    ResourceKey<Item> STRING_PICKAXE = id("string_pickaxe");
    ResourceKey<Item> STRING_AXE = id("string_axe");
    ResourceKey<Item> STRING_HOE = id("string_hoe");
    ResourceKey<Item> STRING_SPEAR = id("string_spear");
    ResourceKey<Item> STRING_MACE = id("string_mace");

    ResourceKey<Item> STRING_BOOTS = id("string_boots");

    static ResourceKey<Item> id(String name) {
        return ResourceKey.create(Registries.ITEM, StringerThings.id(name));
    }
}
