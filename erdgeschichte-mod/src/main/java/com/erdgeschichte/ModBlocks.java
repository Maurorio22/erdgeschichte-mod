package com.erdgeschichte;

import com.erdgeschichte.block.PlantBlock;
import com.erdgeschichte.portal.KarbonPortalBlock;
import com.erdgeschichte.portal.PermPortalBlock;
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
import net.minecraft.world.level.block.SeagrassBlock;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.material.PushReaction;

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
    public static final Block SEED_FERN_LOG = pillar("seed_fern_log");
    public static final Block PSARONIUS_LOG = pillar("psaronius_log");
    public static final Block CORDAITES_LOG = pillar("cordaites_log");
    public static final Block GLOSSOPTERIS_LOG = pillar("glossopteris_log");

    // ---- Blätter
    public static final Block SIGILLARIA_LEAVES = leaves("sigillaria_leaves");
    public static final Block LEPIDODENDRON_LEAVES = leaves("lepidodendron_leaves");
    public static final Block CALAMITES_LEAVES = leaves("calamites_leaves");
    public static final Block SEED_FERN_LEAVES = leaves("seed_fern_leaves");
    public static final Block PSARONIUS_LEAVES = leaves("psaronius_leaves");
    public static final Block CORDAITES_LEAVES = leaves("cordaites_leaves");
    public static final Block GLOSSOPTERIS_LEAVES = leaves("glossopteris_leaves");

    // ---- Setzlinge
    public static final Block SIGILLARIA_SAPLING = sapling("sigillaria");
    public static final Block LEPIDODENDRON_SAPLING = sapling("lepidodendron");
    public static final Block CALAMITES_SAPLING = sapling("calamites");
    public static final Block SEED_FERN_SAPLING = sapling("seed_fern");
    public static final Block PSARONIUS_SAPLING = sapling("psaronius");
    public static final Block CORDAITES_SAPLING = sapling("cordaites");
    public static final Block GLOSSOPTERIS_SAPLING = sapling("glossopteris");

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
    public static final Block ANNULARIA = plant("annularia");
    public static final Block SPHENOPHYLLUM = plant("sphenophyllum");
    public static final Block CLUB_MOSS = plant("club_moss");

    // ---- Gesteine der Karbon-Abfolge (Zyklothem)
    public static final Block SHALE = register("shale",
            new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).strength(1.2f, 3.0f)));
    public static final Block CARBONIFEROUS_SANDSTONE = register("carboniferous_sandstone",
            new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.SANDSTONE)));
    public static final Block ROOT_SOIL = register("root_soil",
            new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.CLAY)));
    public static final Block HARD_COAL = register("hard_coal",
            new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.COAL_BLOCK)));
    public static final Block SIDERITE_ORE = register("siderite_ore",
            new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_ORE)));
    public static final Block PYRITE = register("pyrite",
            new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.RAW_IRON_BLOCK)));
    public static final Block CARBONIFEROUS_LIMESTONE = register("carboniferous_limestone",
            new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).strength(1.5f, 6.0f)));
    public static final Block ROCK_SALT = register("rock_salt",
            new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.CALCITE)));
    public static final Block POTASH_SALT = register("potash_salt",
            new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.CALCITE)));
    /** Seelilie (Crinoide): Unterwasserpflanze, verhält sich wie Seegras. */
    public static final Block CRINOID = crinoid();
    /** Blei-Zink-Erz (Galenit und Sphalerit): entsteht in der Overworld in Erzgängen. */
    public static final Block LEAD_ZINC_ORE = register("lead_zinc_ore",
            new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_ORE)));
    public static final Block TILLITE = register("tillite",
            new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.COBBLESTONE)));
    public static final Block ANTHRACITE_ORE = register("anthracite_ore",
            new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.COAL_ORE)));
    public static final Block FOSSIL_SHALE = register("fossil_shale",
            new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).strength(1.5f, 6.0f)));

    /** Portal in die Karbon-Dimension; hat bewusst kein Item. */
    public static final Block KARBON_PORTAL = Registry.register(BuiltInRegistries.BLOCK, ErdgeschichteMod.id("karbon_portal"),
            new KarbonPortalBlock(BlockBehaviour.Properties.of().noCollission().strength(-1.0f).sound(SoundType.GLASS)
                    .lightLevel(state -> 11).pushReaction(PushReaction.BLOCK).noLootTable()));

    public static final Block PERM_PORTAL = Registry.register(BuiltInRegistries.BLOCK, ErdgeschichteMod.id("perm_portal"),
            new PermPortalBlock(BlockBehaviour.Properties.of().noCollission().strength(-1.0f).sound(SoundType.GLASS)
                    .lightLevel(state -> 11).pushReaction(PushReaction.BLOCK).noLootTable()));

    private ModBlocks() {}

    private static Block crinoid() {
        Block b = register("crinoid", new SeagrassBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SEAGRASS)));
        CUTOUT.add(b);
        return b;
    }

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
    public static List<Block> leavesBlocks() {
        return ALL_LEAVES;
    }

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
        for (Block b : new Block[]{SEED_FERN_LOG, PSARONIUS_LOG, CORDAITES_LOG, GLOSSOPTERIS_LOG}) flam.add(b, 5, 5);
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
