package net.hootowlme.burgermod.event;


import net.hootowlme.burgermod.BurgerMod;
import net.hootowlme.burgermod.entity.ModEntities;
import net.hootowlme.burgermod.entity.custom.LivingBurgerEntity;
import net.hootowlme.burgermod.entity.custom.SlendermanEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.level.levelgen.Heightmap;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;

@EventBusSubscriber(modid = BurgerMod.MOD_ID, bus = EventBusSubscriber.Bus.MOD)
public class ModEventBusEvents {

    @SubscribeEvent
   public static void registerAttributes(EntityAttributeCreationEvent event){
       event.put(ModEntities.LIVING_BURGER.get(), LivingBurgerEntity.createAttributes().build());
       event.put(ModEntities.SLENDERMAN.get(), SlendermanEntity.createAttributes().build());
   }

    @SubscribeEvent
    public static void registerSpawnPlacements(RegisterSpawnPlacementsEvent event) {
        event.register(ModEntities.LIVING_BURGER.get(), SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Mob::checkMobSpawnRules,
                RegisterSpawnPlacementsEvent.Operation.REPLACE);
        event.register(ModEntities.SLENDERMAN.get(), SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Mob::checkMobSpawnRules,
                RegisterSpawnPlacementsEvent.Operation.REPLACE);
    }

}
