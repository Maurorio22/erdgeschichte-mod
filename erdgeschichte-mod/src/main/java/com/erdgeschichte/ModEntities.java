package com.erdgeschichte;

import com.erdgeschichte.entity.Arthropleura;
import com.erdgeschichte.entity.Meganeura;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public final class ModEntities {
    public static final EntityType<Arthropleura> ARTHROPLEURA = register("arthropleura",
            EntityType.Builder.of(Arthropleura::new, MobCategory.CREATURE).sized(1.5f, 0.9f).clientTrackingRange(8));
    public static final EntityType<Meganeura> MEGANEURA = register("meganeura",
            EntityType.Builder.of(Meganeura::new, MobCategory.CREATURE).sized(0.8f, 0.5f).clientTrackingRange(8));

    private ModEntities() {}

    private static <T extends Entity> EntityType<T> register(String name, EntityType.Builder<T> builder) {
        return Registry.register(BuiltInRegistries.ENTITY_TYPE, ErdgeschichteMod.id(name), builder.build(name));
    }

    public static void register() {
        FabricDefaultAttributeRegistry.register(ARTHROPLEURA, Arthropleura.createAttributes());
        FabricDefaultAttributeRegistry.register(MEGANEURA, Meganeura.createAttributes());
    }
}
