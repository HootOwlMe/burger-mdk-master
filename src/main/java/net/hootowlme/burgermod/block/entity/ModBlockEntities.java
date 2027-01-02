package net.hootowlme.burgermod.block.entity;

import net.hootowlme.burgermod.BurgerMod;
import net.hootowlme.burgermod.block.ModBlocks;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModBlockEntities {

    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, BurgerMod.MOD_ID);


    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<AdvancedAnvilBlockEntity>> ADVANCED_ANVIL_BE = BLOCK_ENTITIES.register("advanced_anvil_be", () ->
            BlockEntityType.Builder.of(AdvancedAnvilBlockEntity::new, ModBlocks.ADVANCED_ANVIL.get()).build(null));


    public static void register(IEventBus eventBus){
        BLOCK_ENTITIES.register(eventBus);
    }

}
