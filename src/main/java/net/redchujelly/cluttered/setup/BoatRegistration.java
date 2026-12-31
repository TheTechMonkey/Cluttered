package net.redchujelly.cluttered.setup;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Supplier;
import net.minecraft.core.dispenser.DispenseBehaviorIds;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.vehicle.boat.AbstractBoat;
import net.minecraft.world.entity.vehicle.boat.Boat;
import net.minecraft.world.entity.vehicle.boat.ChestBoat;
import net.minecraft.world.item.BoatItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import net.redchujelly.cluttered.platform.RegistryObject;

/** A boat and a chest boat for every Cluttered wood, set up the same way as the vanilla ones. */
public final class BoatRegistration {
    public record BoatSet(RegistryObject<EntityType<Boat>> boat, RegistryObject<EntityType<ChestBoat>> chestBoat,
                          RegistryObject<Item> boatItem, RegistryObject<Item> chestBoatItem) {
    }

    public static final Map<String, BoatSet> BOATS = new LinkedHashMap<>();

    static {
        for (String wood : List.of("willow", "flowering_willow", "poplar", "flowering_poplar", "crabapple",
                "flowering_crabapple", "sycamore", "fluorescent_maple", "blue_mushroom", "red_mushroom")) {
            BOATS.put(wood, create(wood));
        }
    }

    private BoatRegistration() {
    }

    /** Loads this class, so the boats are queued before the items and entity types get registered. */
    public static void init() {
    }

    public static void addToTab(Consumer<Item> output, String wood) {
        output.accept(BOATS.get(wood).boatItem().get());
        output.accept(BOATS.get(wood).chestBoatItem().get());
    }

    private static BoatSet create(String wood) {
        String boatName = wood + "_boat";
        String chestBoatName = wood + "_chest_boat";
        RegistryObject<EntityType<Boat>> boat = EntityTypeRegistration.ENTITY_TYPES.register(boatName,
                () -> sized(EntityType.Builder.<Boat>of((type, level) -> new Boat(type, level, () -> BOATS.get(wood).boatItem().get()), MobCategory.MISC), boatName));
        RegistryObject<EntityType<ChestBoat>> chestBoat = EntityTypeRegistration.ENTITY_TYPES.register(chestBoatName,
                () -> sized(EntityType.Builder.<ChestBoat>of((type, level) -> new ChestBoat(type, level, () -> BOATS.get(wood).chestBoatItem().get()), MobCategory.MISC), chestBoatName));
        return new BoatSet(boat, chestBoat, item(boatName, boat), item(chestBoatName, chestBoat));
    }

    private static <T extends AbstractBoat> EntityType<T> sized(EntityType.Builder<T> builder, String name) {
        return builder.noLootTable().sized(1.375F, 0.5625F).eyeHeight(0.5625F).clientTrackingRange(10)
                .build(EntityTypeRegistration.ENTITY_TYPES.key(name));
    }

    private static <T extends AbstractBoat> RegistryObject<Item> item(String name, Supplier<EntityType<T>> type) {
        return ItemRegistration.ITEMS.register(name, () -> new BoatItem(new Item.Properties()
                .setId(ItemRegistration.ITEMS.key(name))
                .cookingFuel(ContextIntProviders.COOKING_TIME_BOATS)
                .stacksTo(1)
                .spawns(type.get())
                .dispensed(DispenseBehaviorIds.BOAT)));
    }
}
