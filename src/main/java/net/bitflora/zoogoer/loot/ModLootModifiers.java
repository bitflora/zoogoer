package net.bitflora.zoogoer.loot;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.bitflora.zoogoer.ZooGoerMod;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.world.level.storage.loot.predicates.AllOfCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ModLootModifiers {
    public static final DeferredRegister<MapCodec<? extends IGlobalLootModifier>> LOOT_MODIFIER_SERIALIZERS =
            DeferredRegister.create(NeoForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS, ZooGoerMod.MOD_ID);

    public static final DeferredHolder<MapCodec<? extends IGlobalLootModifier>, MapCodec<? extends IGlobalLootModifier>> ADD_ITEM =
            LOOT_MODIFIER_SERIALIZERS.register("add_item", AddItemModifier.CODEC);
    public static final DeferredHolder<MapCodec<? extends IGlobalLootModifier>, MapCodec<? extends IGlobalLootModifier>> ADD_SUS_SAND_ITEM =
            LOOT_MODIFIER_SERIALIZERS.register("add_sus_sand_item", AddSusSandItemModifier.CODEC);

    // Read the legacy array and write its equivalent as a single condition.
    static MapCodec<Optional<Holder<LootItemCondition>>> conditionCodec() {
        return RecordCodecBuilder.mapCodec(instance -> instance.group(
                LootItemCondition.CODEC.optionalFieldOf("condition")
                        .<Optional<Holder<LootItemCondition>>>forGetter(condition -> condition),
                LootItemCondition.CODEC.listOf().optionalFieldOf("conditions", List.of())
                        .forGetter(condition -> List.of())
        ).apply(instance, ModLootModifiers::combineConditions));
    }

    static final MapCodec<Integer> PRIORITY_CODEC =
            Codec.INT.optionalFieldOf("priority", IGlobalLootModifier.DEFAULT_PRIORITY);

    private static Optional<Holder<LootItemCondition>> combineConditions(
            Optional<Holder<LootItemCondition>> condition, List<Holder<LootItemCondition>> legacyConditions) {
        if (legacyConditions.isEmpty()) {
            return condition;
        }

        var terms = new ArrayList<>(legacyConditions);
        condition.ifPresent(terms::add);
        return Optional.of(Holder.direct(AllOfCondition.allOf(HolderSet.direct(terms))));
    }

    public static void register(IEventBus eventBus) {
        LOOT_MODIFIER_SERIALIZERS.register(eventBus);
    }
}
