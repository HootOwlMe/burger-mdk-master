package net.hootowlme.burgermod.villager;

import com.google.common.collect.ImmutableSet;
import net.hootowlme.burgermod.BurgerMod;
import net.hootowlme.burgermod.block.ModBlocks;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.ai.village.poi.PoiType;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModVillagers {


    public static final DeferredRegister<PoiType> POI_TYPES =
            DeferredRegister.create(BuiltInRegistries.POINT_OF_INTEREST_TYPE, BurgerMod.MOD_ID);

    public static final DeferredRegister<VillagerProfession> VILLAGER_PROFESSIONS =
            DeferredRegister.create(BuiltInRegistries.VILLAGER_PROFESSION, BurgerMod.MOD_ID);

    public static final DeferredHolder<PoiType, PoiType> SOUND_POI = POI_TYPES.register("sound_poi", () ->
            new PoiType(ImmutableSet.copyOf(ModBlocks.BURGER_SOUND.get().getStateDefinition().getPossibleStates()), 1, 1));

    public static final DeferredHolder<VillagerProfession, VillagerProfession> BURGER_MASTER = VILLAGER_PROFESSIONS.register("burgermaster", () -> new VillagerProfession("burgermaster", holder -> holder.value() == SOUND_POI.get(), holder -> holder.value() == SOUND_POI.get(), ImmutableSet.of(), ImmutableSet.of(), SoundEvents.VILLAGER_WORK_FISHERMAN));


    public static void register(IEventBus eventBus) {

        POI_TYPES.register(eventBus);
        VILLAGER_PROFESSIONS.register(eventBus);

    }

}
