package com.erdgeschichte;

import com.erdgeschichte.entity.Arthropleura;
import com.erdgeschichte.entity.Eurypterid;
import com.erdgeschichte.entity.Ichthyostega;
import com.erdgeschichte.entity.Meganeura;
import com.erdgeschichte.entity.Orthoceras;
import com.erdgeschichte.entity.Trilobite;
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

    public static final EntityType<Trilobite> TRILOBITE = register("trilobite",
            EntityType.Builder.of(Trilobite::new, MobCategory.WATER_AMBIENT).sized(0.7f, 0.3f).clientTrackingRange(4));
    public static final EntityType<Orthoceras> ORTHOCERAS = register("orthoceras",
            EntityType.Builder.of(Orthoceras::new, MobCategory.WATER_AMBIENT).sized(1.0f, 0.6f).clientTrackingRange(4));

    public static final EntityType<Ichthyostega> ICHTHYOSTEGA = register("ichthyostega",
            EntityType.Builder.of(Ichthyostega::new, MobCategory.CREATURE).sized(0.9f, 0.5f).clientTrackingRange(8));
    public static final EntityType<Eurypterid> EURYPTERID = register("eurypterid",
            EntityType.Builder.of(Eurypterid::new, MobCategory.WATER_AMBIENT).sized(0.9f, 0.4f).clientTrackingRange(4));

    private ModEntities() {}

    private static <T extends Entity> EntityType<T> register(String name, EntityType.Builder<T> builder) {
        return Registry.register(BuiltInRegistries.ENTITY_TYPE, ErdgeschichteMod.id(name), builder.build(name));
    }

    public static void register() {
        FabricDefaultAttributeRegistry.register(ARTHROPLEURA, Arthropleura.createAttributes());
        FabricDefaultAttributeRegistry.register(MEGANEURA, Meganeura.createAttributes());
        FabricDefaultAttributeRegistry.register(TRILOBITE, Trilobite.createAttributes());
        FabricDefaultAttributeRegistry.register(ORTHOCERAS, Orthoceras.createAttributes());
        FabricDefaultAttributeRegistry.register(ICHTHYOSTEGA, Ichthyostega.createAttributes());
        FabricDefaultAttributeRegistry.register(EURYPTERID, Eurypterid.createAttributes());
    }
}
