package com.erdgeschichte;

import com.erdgeschichte.block.PlantBlock;
import net.fabricmc.fabric.api.registry.CompostingChanceRegistry;
import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;
import net.fabricmc.fabric.api.registry.StrippableBlockRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DoubleHighBlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ButtonBlock;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.FenceBlock;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.PressurePlateBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;

public final class ModBlocks {
    /** Reihenfolge im Kreativ-Reiter. Muss vor allen Blöcken deklariert sein. */
    public static final List<ItemLike> TAB_ITEMS = new ArrayList<>();
    private static final List<Block> ALL_LEAVES = new ArrayList<>();
    private static final List<Block> ALL_SAPLINGS = new ArrayList<>();
    private static final List<Block> ALL_PLANTS = new ArrayList<>();
    private static final List<Block> CUTOUT = new ArrayList<>();

    // ---- Stämme
    public static final Block SIGILLARIA_LOG = pillar("sigillaria_log");
    public static final Block LEPIDODENDRON_LOG = pillar("lepidodendron_log");
    public static final Block CALAMITES_STEM = pillar("calamites_stem");

    // ---- Blätter
    public static final Block SIGILLARIA_LEAVES = leaves("sigillaria_leaves");
    public static final Block LEPIDODENDRON_LEAVES = leaves("lepidodendron_leaves");
    public static final Block CALAMITES_LEAVES = leaves("calamites_leaves");

    // ---- Setzlinge
    public static final Block SIGILLARIA_SAPLING = sapling("sigillaria");
    public static final Block LEPIDODENDRON_SAPLING = sapling("lepidodendron");
    public static final Block CALAMITES_SAPLING = sapling("calamites");

    // ---- Holzsets (Bretter, Treppen, Stufen, Zäune, Türen ...)
    public static final WoodSet SIGILLARIA = wood("sigillaria", "sigillaria_log", SIGILLARIA_LOG);
    public static final WoodSet LEPIDODENDRON = wood("lepidodendron", "lepidodendron_log", LEPIDODENDRON_LOG);
    public static final WoodSet CALAMITES = wood("calamites", "calamites_stem", CALAMITES_STEM);

    // ---- Boden, Pflanzen, Gesteine
    /** Torf: Ausgangsmaterial der Steinkohle, bildet den Boden der Karbon-Sümpfe. */
    public static final Block PEAT = register("peat",
            new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.DIRT).sound(SoundType.MUD)));
    public static final Block HORSETAIL = plant("horsetail");
    public static final Block SEED_FERN = plant("seed_fern");
    public static final Block ANTHRACITE_ORE = register("anthracite_ore",
            new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.COAL_ORE)));
    public static final Block FOSSIL_SHALE = register("fossil_shale",
            new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).strength(1.5f, 6.0f)));

    private ModBlocks() {}

    /** Alle Blöcke eines Holzes. */
    public record WoodSet(String type, Block log, Block strippedLog, Block wood, Block strippedWood,
                          Block planks, Block stairs, Block slab, Block fence, Block fenceGate,
                          Block door, Block trapdoor, Block button, Block pressurePlate) {}

    private static BlockBehaviour.Properties copy(Block block) {
        return BlockBehaviour.Properties.ofFullCopy(block);
    }

    private static Block pillar(String name) {
        return register(name, new RotatedPillarBlock(copy(Blocks.OAK_LOG)));
    }

    private static Block leaves(String name) {
        Block b = register(name, new LeavesBlock(copy(Blocks.OAK_LEAVES)));
        ALL_LEAVES.add(b);
        return b;
    }

    private static Block sapling(String type) {
        TreeGrower grower = new TreeGrower(type, Optional.empty(),
                Optional.of(ResourceKey.<ConfiguredFeature<?, ?>>create(Registries.CONFIGURED_FEATURE, ErdgeschichteMod.id(type))),
                Optional.empty());
        Block b = register(type + "_sapling", new SaplingBlock(grower, copy(Blocks.OAK_SAPLING)));
        ALL_SAPLINGS.add(b);
        CUTOUT.add(b);
        return b;
    }

    private static Block plant(String name) {
        Block b = register(name, new PlantBlock(copy(Blocks.FERN)));
        ALL_PLANTS.add(b);
        CUTOUT.add(b);
        return b;
    }

    private static WoodSet wood(String type, String logName, Block log) {
        Block strippedLog = pillar("stripped_" + logName);
        Block wood = pillar(type + "_wood");
        Block strippedWood = pillar("stripped_" + type + "_wood");
        Block planks = register(type + "_planks", new Block(copy(Blocks.OAK_PLANKS)));
        Block stairs = register(type + "_stairs", new StairBlock(planks.defaultBlockState(), copy(Blocks.OAK_STAIRS)));
        Block slab = register(type + "_slab", new SlabBlock(copy(Blocks.OAK_SLAB)));
        Block fence = register(type + "_fence", new FenceBlock(copy(Blocks.OAK_FENCE)));
        Block gate = register(type + "_fence_gate", new FenceGateBlock(WoodType.OAK, copy(Blocks.OAK_FENCE_GATE)));
        Block door = register(type + "_door", new DoorBlock(BlockSetType.OAK, copy(Blocks.OAK_DOOR)),
                b -> new DoubleHighBlockItem(b, new Item.Properties()));
        Block trapdoor = register(type + "_trapdoor", new TrapDoorBlock(BlockSetType.OAK, copy(Blocks.OAK_TRAPDOOR)));
        Block button = register(type + "_button", new ButtonBlock(BlockSetType.OAK, 30, copy(Blocks.OAK_BUTTON)));
        Block plate = register(type + "_pressure_plate", new PressurePlateBlock(BlockSetType.OAK, copy(Blocks.OAK_PRESSURE_PLATE)));
        CUTOUT.add(door);
        CUTOUT.add(trapdoor);
        return new WoodSet(type, log, strippedLog, wood, strippedWood, planks, stairs, slab, fence, gate,
                door, trapdoor, button, plate);
    }

    private static Block register(String name, Block block) {
        return register(name, block, b -> new BlockItem(b, new Item.Properties()));
    }

    private static Block register(String name, Block block, Function<Block, Item> itemFactory) {
        Registry.register(BuiltInRegistries.BLOCK, ErdgeschichteMod.id(name), block);
        Item item = Registry.register(BuiltInRegistries.ITEM, ErdgeschichteMod.id(name), itemFactory.apply(block));
        TAB_ITEMS.add(item);
        return block;
    }

    /** Blöcke, die im Client mit "cutout" gerendert werden (Setzlinge, Pflanzen, Türen, Falltüren). */
    public static List<Block> cutoutBlocks() {
        return CUTOUT;
    }

    public static void register() {
        FlammableBlockRegistry flam = FlammableBlockRegistry.getDefaultInstance();
        for (WoodSet s : new WoodSet[]{SIGILLARIA, LEPIDODENDRON, CALAMITES}) {
            StrippableBlockRegistry.register(s.log(), s.strippedLog());
            StrippableBlockRegistry.register(s.wood(), s.strippedWood());
            for (Block b : new Block[]{s.log(), s.strippedLog(), s.wood(), s.strippedWood()}) flam.add(b, 5, 5);
            for (Block b : new Block[]{s.planks(), s.slab(), s.stairs(), s.fence(), s.fenceGate()}) flam.add(b, 5, 20);
        }
        for (Block b : ALL_LEAVES) {
            flam.add(b, 30, 60);
            CompostingChanceRegistry.INSTANCE.add(b, 0.3f);
        }
        for (Block b : ALL_SAPLINGS) CompostingChanceRegistry.INSTANCE.add(b, 0.3f);
        for (Block b : ALL_PLANTS) {
            flam.add(b, 60, 100);
            CompostingChanceRegistry.INSTANCE.add(b, 0.65f);
        }
    }
}
