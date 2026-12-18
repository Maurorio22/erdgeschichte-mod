package com.erdgeschichte;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.fabric.api.registry.FuelRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;

import java.util.ArrayList;
import java.util.List;

public final class ModItems {
    private static final List<ItemLike> EXTRA = new ArrayList<>();

    /** Braunkohle: entsteht aus Torf (erste Stufe der Inkohlung). */
    public static final Item LIGNITE = item("lignite");
    /** Anthrazit: höchster Inkohlungsgrad, sehr guter Brennstoff. */
    public static final Item ANTHRACITE = item("anthracite");
    /** Pflanzenfossil aus Fossilschiefer. */
    public static final Item PLANT_FOSSIL = item("plant_fossil");

    public static final ResourceKey<CreativeModeTab> TAB =
            ResourceKey.create(Registries.CREATIVE_MODE_TAB, ErdgeschichteMod.id("erdgeschichte"));

    private ModItems() {}

    private static Item item(String name) {
        Item i = Registry.register(BuiltInRegistries.ITEM, ErdgeschichteMod.id(name), new Item(new Item.Properties()));
        EXTRA.add(i);
        return i;
    }

    public static void register() {
        FuelRegistry.INSTANCE.add(ModBlocks.PEAT, 400);
        FuelRegistry.INSTANCE.add(LIGNITE, 1000);
        FuelRegistry.INSTANCE.add(ANTHRACITE, 2400);

        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, TAB, FabricItemGroup.builder()
                .title(Component.translatable("itemGroup.erdgeschichte"))
                .icon(() -> new ItemStack(ModBlocks.LEPIDODENDRON_SAPLING))
                .displayItems((params, output) -> {
                    for (ItemLike i : ModBlocks.TAB_ITEMS) output.accept(i);
                    for (ItemLike i : EXTRA) output.accept(i);
                })
                .build());
    }
}
