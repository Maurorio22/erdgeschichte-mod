package com.erdgeschichte.world;

import com.erdgeschichte.ErdgeschichteMod;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.ProcessorLists;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.levelgen.structure.pools.StructurePoolElement;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorList;

/**
 * Fügt das Geologenhaus (data/erdgeschichte/structure/village/geologist_house.nbt) den Haus-Pools
 * aller fünf Dorftypen hinzu. Das Gewicht entspricht der Anzahl der Einträge in der Pool-Liste.
 */
public final class VillageGeologistHouse {
    private static final String[] VILLAGE_TYPES = {"plains", "desert", "savanna", "snowy", "taiga"};
    private static final int WEIGHT = 3;

    private VillageGeologistHouse() {}

    public static void register() {
        ServerLifecycleEvents.SERVER_STARTING.register(VillageGeologistHouse::addToPools);
    }

    private static void addToPools(MinecraftServer server) {
        Registry<StructureTemplatePool> pools = server.registryAccess().registryOrThrow(Registries.TEMPLATE_POOL);
        Registry<StructureProcessorList> processors = server.registryAccess().registryOrThrow(Registries.PROCESSOR_LIST);
        Holder<StructureProcessorList> empty = processors.getHolderOrThrow(ProcessorLists.EMPTY);
        String piece = ErdgeschichteMod.id("village/geologist_house").toString();

        for (String type : VILLAGE_TYPES) {
            StructureTemplatePool pool = pools.get(ResourceLocation.withDefaultNamespace("village/" + type + "/houses"));
            if (pool == null) continue;
            StructurePoolElement element = StructurePoolElement.legacy(piece, empty).apply(StructureTemplatePool.Projection.RIGID);
            for (int i = 0; i < WEIGHT; i++) {
                pool.templates.add(element);
            }
        }
    }
}
