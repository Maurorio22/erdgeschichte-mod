package com.erdgeschichte;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.fabric.api.registry.FuelRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import com.erdgeschichte.item.EraCardItem;
import net.minecraft.world.item.BoneMealItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.MobBucketItem;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.material.Fluids;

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
    /** Chitin: Panzerreste der Riesengliederfüßer (Dünger). */
    public static final Item CHITIN = item("chitin");
    // Blei-Zink-Erz
    public static final Item RAW_LEAD_ZINC = item("raw_lead_zinc");
    public static final Item LEAD_INGOT = item("lead_ingot");
    public static final Item ZINC_INGOT = item("zinc_ingot");
    // Inventarkarten der Erdzeitalter
    public static final Item KARBON_CARD = Registry.register(BuiltInRegistries.ITEM, ErdgeschichteMod.id("karbon_card"),
            new EraCardItem("karbon", new Item.Properties().stacksTo(1)));
    public static final Item PERM_CARD = Registry.register(BuiltInRegistries.ITEM, ErdgeschichteMod.id("perm_card"),
            new EraCardItem("perm", new Item.Properties().stacksTo(1)));
    public static final Item SALT = item("salt");
    /** Kalidünger: wirkt wie Knochenmehl. */
    public static final Item POTASH = Registry.register(BuiltInRegistries.ITEM, ErdgeschichteMod.id("potash"),
            new BoneMealItem(new Item.Properties()));
    /** Geologenhammer: gleiche Werte wie eine Eisenspitzhacke. */
    public static final Item GEOLOGIST_HAMMER = Registry.register(BuiltInRegistries.ITEM, ErdgeschichteMod.id("geologist_hammer"),
            new PickaxeItem(Tiers.IRON, new Item.Properties().attributes(PickaxeItem.createAttributes(Tiers.IRON, 1.0f, -2.8f))));
    /** Lepidostrobus: Zapfen der Schuppenbäume; enthält Sporen. */
    public static final Item LEPIDOSTROBUS = item("lepidostrobus");
    /** Sporen wirken wie Knochenmehl. */
    public static final Item SPORES = Registry.register(BuiltInRegistries.ITEM, ErdgeschichteMod.id("spores"),
            new BoneMealItem(new Item.Properties()));
    public static final Item ARTHROPLEURA_SPAWN_EGG = egg("arthropleura_spawn_egg",
            new SpawnEggItem(ModEntities.ARTHROPLEURA, 0x4A3828, 0xC08A48, new Item.Properties()));
    public static final Item TRILOBITE_BUCKET = egg("trilobite_bucket",
            new MobBucketItem(ModEntities.TRILOBITE, Fluids.WATER, SoundEvents.BUCKET_EMPTY_FISH, new Item.Properties().stacksTo(1)));
    public static final Item ORTHOCERAS_BUCKET = egg("orthoceras_bucket",
            new MobBucketItem(ModEntities.ORTHOCERAS, Fluids.WATER, SoundEvents.BUCKET_EMPTY_FISH, new Item.Properties().stacksTo(1)));
    public static final Item EURYPTERID_BUCKET = egg("eurypterid_bucket",
            new MobBucketItem(ModEntities.EURYPTERID, Fluids.WATER, SoundEvents.BUCKET_EMPTY_FISH, new Item.Properties().stacksTo(1)));
    public static final Item EURYPTERID_SPAWN_EGG = egg("eurypterid_spawn_egg",
            new SpawnEggItem(ModEntities.EURYPTERID, 0x7A5C34, 0xC9A45E, new Item.Properties()));
    public static final Item ICHTHYOSTEGA_SPAWN_EGG = egg("ichthyostega_spawn_egg",
            new SpawnEggItem(ModEntities.ICHTHYOSTEGA, 0x5C6B3A, 0xB5A060, new Item.Properties()));
    public static final Item XENACANTHUS_BUCKET = egg("xenacanthus_bucket",
            new MobBucketItem(ModEntities.XENACANTHUS, Fluids.WATER, SoundEvents.BUCKET_EMPTY_FISH, new Item.Properties().stacksTo(1)));
    public static final Item HYLONOMUS_SPAWN_EGG = egg("hylonomus_spawn_egg",
            new SpawnEggItem(ModEntities.HYLONOMUS, 0x6B5A2E, 0xC9B26A, new Item.Properties()));
    public static final Item PULMONOSCORPIUS_SPAWN_EGG = egg("pulmonoscorpius_spawn_egg",
            new SpawnEggItem(ModEntities.PULMONOSCORPIUS, 0x3A2A1C, 0xC08A48, new Item.Properties()));
    public static final Item XENACANTHUS_SPAWN_EGG = egg("xenacanthus_spawn_egg",
            new SpawnEggItem(ModEntities.XENACANTHUS, 0x4A5E4A, 0xA8B08A, new Item.Properties()));
    public static final Item DIMETRODON_SPAWN_EGG = egg("dimetrodon_spawn_egg",
            new SpawnEggItem(ModEntities.DIMETRODON, 0x7A3B2A, 0xD9A05A, new Item.Properties()));
    public static final Item GORGONOPSID_SPAWN_EGG = egg("gorgonopsid_spawn_egg",
            new SpawnEggItem(ModEntities.GORGONOPSID, 0x5A4B3A, 0xE0D2AE, new Item.Properties()));
    public static final Item EDAPHOSAURUS_SPAWN_EGG = egg("edaphosaurus_spawn_egg",
            new SpawnEggItem(ModEntities.EDAPHOSAURUS, 0x6F7A3A, 0xC8A050, new Item.Properties()));
    public static final Item DICYNODONT_SPAWN_EGG = egg("dicynodont_spawn_egg",
            new SpawnEggItem(ModEntities.DICYNODONT, 0x8A7A5A, 0xB5503A, new Item.Properties()));
    public static final Item TRILOBITE_SPAWN_EGG = egg("trilobite_spawn_egg",
            new SpawnEggItem(ModEntities.TRILOBITE, 0x5A4C36, 0xB59B6A, new Item.Properties()));
    public static final Item ORTHOCERAS_SPAWN_EGG = egg("orthoceras_spawn_egg",
            new SpawnEggItem(ModEntities.ORTHOCERAS, 0xE0D2AE, 0x8A5A3C, new Item.Properties()));
    public static final Item MEGANEURA_SPAWN_EGG = egg("meganeura_spawn_egg",
            new SpawnEggItem(ModEntities.MEGANEURA, 0x2E7A64, 0xC9B26A, new Item.Properties()));

    public static final ResourceKey<CreativeModeTab> TAB =
            ResourceKey.create(Registries.CREATIVE_MODE_TAB, ErdgeschichteMod.id("erdgeschichte"));

    private ModItems() {}

    private static Item item(String name) {
        Item i = Registry.register(BuiltInRegistries.ITEM, ErdgeschichteMod.id(name), new Item(new Item.Properties()));
        EXTRA.add(i);
        return i;
    }

    private static Item egg(String name, Item item) {
        Item i = Registry.register(BuiltInRegistries.ITEM, ErdgeschichteMod.id(name), item);
        EXTRA.add(i);
        return i;
    }

    public static void register() {
        FuelRegistry.INSTANCE.add(ModBlocks.PEAT, 400);
        FuelRegistry.INSTANCE.add(LIGNITE, 1000);
        FuelRegistry.INSTANCE.add(ANTHRACITE, 2400);
        FuelRegistry.INSTANCE.add(ModBlocks.HARD_COAL, 16000);
        EXTRA.add(SPORES);
        EXTRA.add(POTASH);
        EXTRA.add(KARBON_CARD);
        EXTRA.add(PERM_CARD);
        EXTRA.add(GEOLOGIST_HAMMER);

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
