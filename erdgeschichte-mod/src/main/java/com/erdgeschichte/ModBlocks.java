package com.erdgeschichte;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;

public final class ModBlocks {
    public static final Block SIGILLARIA_LOG = log("sigillaria_log");
    public static final Block LEPIDODENDRON_LOG = log("lepidodendron_log");
    public static final Block CALAMITES_STEM = log("calamites_stem");

    public static final Block SIGILLARIA_LEAVES = leaves("sigillaria_leaves");
    public static final Block LEPIDODENDRON_LEAVES = leaves("lepidodendron_leaves");
    public static final Block CALAMITES_LEAVES = leaves("calamites_leaves");

    /** Torf: Ausgangsmaterial der Steinkohle, bildet den Boden der Karbon-Sümpfe. */
    public static final Block PEAT = register("peat",
            new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.DIRT).sound(SoundType.MUD)));

    private ModBlocks() {}

    private static Block log(String name) {
        return register(name, new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG)));
    }

    private static Block leaves(String name) {
        return register(name, new LeavesBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES)));
    }

    private static Block register(String name, Block block) {
        Registry.register(BuiltInRegistries.BLOCK, ErdgeschichteMod.id(name), block);
        Registry.register(BuiltInRegistries.ITEM, ErdgeschichteMod.id(name), new BlockItem(block, new Item.Properties()));
        return block;
    }

    public static void register() {
        FlammableBlockRegistry flam = FlammableBlockRegistry.getDefaultInstance();
        for (Block b : new Block[]{SIGILLARIA_LOG, LEPIDODENDRON_LOG, CALAMITES_STEM}) flam.add(b, 5, 5);
        for (Block b : new Block[]{SIGILLARIA_LEAVES, LEPIDODENDRON_LEAVES, CALAMITES_LEAVES}) flam.add(b, 30, 60);

        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.NATURAL_BLOCKS).register(entries -> {
            entries.accept(SIGILLARIA_LOG);
            entries.accept(LEPIDODENDRON_LOG);
            entries.accept(CALAMITES_STEM);
            entries.accept(SIGILLARIA_LEAVES);
            entries.accept(LEPIDODENDRON_LEAVES);
            entries.accept(CALAMITES_LEAVES);
            entries.accept(PEAT);
        });
    }
}
