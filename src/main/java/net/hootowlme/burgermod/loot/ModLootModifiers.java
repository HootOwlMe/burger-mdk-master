package net.hootowlme.burgermod.loot;

import com.mojang.serialization.MapCodec;
import net.hootowlme.burgermod.BurgerMod;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public class ModLootModifiers {

    public static final DeferredRegister<MapCodec<? extends IGlobalLootModifier>> LOOT_MODIFIER_SERIALIZERS =
            DeferredRegister.create(NeoForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS, BurgerMod.MOD_ID);


    public static final DeferredHolder<MapCodec<? extends IGlobalLootModifier>, MapCodec<AddItemModifier>> ADD_ITEM = LOOT_MODIFIER_SERIALIZERS.register("add_item", () -> AddItemModifier.CODEC);
    public static final DeferredHolder<MapCodec<? extends IGlobalLootModifier>, MapCodec<AddSusSandItemModifier>> ADD_SUS_SAND_ITEM = LOOT_MODIFIER_SERIALIZERS.register("add_sus_sand_item", () -> AddSusSandItemModifier.CODEC);


    public static void register(IEventBus eventBus){

        LOOT_MODIFIER_SERIALIZERS.register(eventBus);

    }


}
