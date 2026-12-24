package com.erdgeschichte;

import com.erdgeschichte.entity.Arthropleura;
import com.erdgeschichte.entity.Eurypterid;
import com.erdgeschichte.entity.HostileBeast;
import com.erdgeschichte.entity.PassiveBeast;
import com.erdgeschichte.entity.Pulmonoscorpius;
import com.erdgeschichte.entity.Xenacanthus;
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

    // Karbon
    public static final EntityType<PassiveBeast> HYLONOMUS = register("hylonomus",
            EntityType.Builder.of(PassiveBeast::new, MobCategory.CREATURE).sized(0.5f, 0.3f).clientTrackingRange(8));
    public static final EntityType<Pulmonoscorpius> PULMONOSCORPIUS = register("pulmonoscorpius",
            EntityType.Builder.of(Pulmonoscorpius::new, MobCategory.MONSTER).sized(1.0f, 0.6f).clientTrackingRange(8));
    public static final EntityType<Xenacanthus> XENACANTHUS = register("xenacanthus",
            EntityType.Builder.of(Xenacanthus::new, MobCategory.WATER_CREATURE).sized(1.0f, 0.5f).clientTrackingRange(4));
    // Perm
    public static final EntityType<HostileBeast> DIMETRODON = register("dimetrodon",
            EntityType.Builder.of(HostileBeast::new, MobCategory.MONSTER).sized(1.4f, 1.0f).clientTrackingRange(8));
    public static final EntityType<HostileBeast> GORGONOPSID = register("gorgonopsid",
            EntityType.Builder.of(HostileBeast::new, MobCategory.MONSTER).sized(1.5f, 1.3f).clientTrackingRange(8));
    public static final EntityType<PassiveBeast> EDAPHOSAURUS = register("edaphosaurus",
            EntityType.Builder.of(PassiveBeast::new, MobCategory.CREATURE).sized(1.3f, 0.9f).clientTrackingRange(8));
    public static final EntityType<PassiveBeast> DICYNODONT = register("dicynodont",
            EntityType.Builder.of(PassiveBeast::new, MobCategory.CREATURE).sized(1.3f, 1.0f).clientTrackingRange(8));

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
        FabricDefaultAttributeRegistry.register(HYLONOMUS, PassiveBeast.attributes(6.0, 0.25));
        FabricDefaultAttributeRegistry.register(PULMONOSCORPIUS, HostileBeast.attributes(24.0, 4.0, 0.27));
        FabricDefaultAttributeRegistry.register(XENACANTHUS, Xenacanthus.createAttributes());
        FabricDefaultAttributeRegistry.register(DIMETRODON, HostileBeast.attributes(30.0, 5.0, 0.23));
        FabricDefaultAttributeRegistry.register(GORGONOPSID, HostileBeast.attributes(40.0, 7.0, 0.27));
        FabricDefaultAttributeRegistry.register(EDAPHOSAURUS, PassiveBeast.attributes(20.0, 0.2));
        FabricDefaultAttributeRegistry.register(DICYNODONT, PassiveBeast.attributes(24.0, 0.2));
    }
}
