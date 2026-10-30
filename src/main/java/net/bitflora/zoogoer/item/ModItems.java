package net.bitflora.zoogoer.item;

import net.bitflora.zoogoer.ZooGoerMod;
import net.bitflora.zoogoer.entity.ModEntities;
import net.minecraft.world.item.*;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems(ZooGoerMod.MOD_ID);

    public static final DeferredItem<Item> ZOO_GOER_SPAWN_EGG = ITEMS.registerItem("zoo_goer_spawn_egg",
            properties -> new SpawnEggItem(properties.spawnEgg(ModEntities.ZOO_GOER.get())));

    public static final DeferredItem<Item> BIRD_ZOO_GOER_SPAWN_EGG = ITEMS.registerItem("bird_zoo_goer_spawn_egg",
            properties -> new SpawnEggItem(properties.spawnEgg(ModEntities.BIRD_ZOO_GOER.get())));

    public static final DeferredItem<Item> FISH_ZOO_GOER_SPAWN_EGG = ITEMS.registerItem("fish_zoo_goer_spawn_egg",
            properties -> new SpawnEggItem(properties.spawnEgg(ModEntities.FISH_ZOO_GOER.get())));

    public static final DeferredItem<Item> HERP_ZOO_GOER_SPAWN_EGG = ITEMS.registerItem("herp_zoo_goer_spawn_egg",
            properties -> new SpawnEggItem(properties.spawnEgg(ModEntities.HERP_ZOO_GOER.get())));

    public static final DeferredItem<Item> MONSTER_ZOO_GOER_SPAWN_EGG = ITEMS.registerItem("monster_zoo_goer_spawn_egg",
            properties -> new SpawnEggItem(properties.spawnEgg(ModEntities.MONSTER_ZOO_GOER.get())));

    public static final DeferredItem<Item> STAR_ZOO_GOER_SPAWN_EGG = ITEMS.registerItem("star_zoo_goer_spawn_egg",
            properties -> new SpawnEggItem(properties.spawnEgg(ModEntities.STAR_ZOO_GOER.get())));

    public static final DeferredItem<Item> STEVE_SPAWN_EGG = ITEMS.registerItem("steve_spawn_egg",
            properties -> new AnimatedSpawnEggItem(ModEntities.STEVE_MOB, properties));


    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
