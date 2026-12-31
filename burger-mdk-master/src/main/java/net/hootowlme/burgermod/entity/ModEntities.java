package net.hootowlme.burgermod.entity;

import net.hootowlme.burgermod.BurgerMod;
import net.hootowlme.burgermod.entity.custom.LivingBurgerEntity;
import net.hootowlme.burgermod.entity.custom.SlendermanEntity;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(BuiltInRegistries.ENTITY_TYPE, BurgerMod.MOD_ID);


    public static final DeferredHolder<EntityType<?>, EntityType<LivingBurgerEntity>> LIVING_BURGER =
            ENTITY_TYPES.register("living_burger", () -> EntityType.Builder.of(LivingBurgerEntity::new, MobCategory.CREATURE)
                    .sized(1f, 1f).build("living_burger"));

    public static final DeferredHolder<EntityType<?>, EntityType<SlendermanEntity>> SLENDERMAN =
            ENTITY_TYPES.register("slenderman", () -> EntityType.Builder.of(SlendermanEntity::new, MobCategory.MONSTER)
                    .sized(0.5f,3f).build("slenderman"));


    public static void register(IEventBus eventBus){
        ENTITY_TYPES.register(eventBus);
    }

}
