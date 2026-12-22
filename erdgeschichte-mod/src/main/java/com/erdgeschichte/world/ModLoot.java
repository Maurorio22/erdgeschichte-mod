package com.erdgeschichte.world;

import com.erdgeschichte.ModItems;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;

/** Fügt den Geologenhammer zu Dorftruhen hinzu. */
public final class ModLoot {
    private ModLoot() {}

    public static void register() {
        LootTableEvents.MODIFY.register((key, tableBuilder, source, registries) -> {
            if (!source.isBuiltin()) return;
            float chance;
            if (BuiltInLootTables.VILLAGE_TOOLSMITH.equals(key)) chance = 0.30f;
            else if (BuiltInLootTables.VILLAGE_MASON.equals(key)) chance = 0.20f;
            else return;
            tableBuilder.withPool(LootPool.lootPool()
                    .when(LootItemRandomChanceCondition.randomChance(chance))
                    .add(LootItem.lootTableItem(ModItems.GEOLOGIST_HAMMER)));
        });
    }
}
