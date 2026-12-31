package net.hootowlme.burgermod.recipe;

import net.hootowlme.burgermod.BurgerMod;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModRecipes {

    public static final DeferredRegister<RecipeSerializer<?>> SERIALIZER =
            DeferredRegister.create(BuiltInRegistries.RECIPE_SERIALIZER, BurgerMod.MOD_ID);

    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<AdvancedAnvilRecipe>> ADVANCED_ANVIL_SERIALIZER =
            SERIALIZER.register("advanced_anvil_enchanting", () -> AdvancedAnvilRecipe.Serializer.INSTANCE);


    public static void register(IEventBus eventBus){
        SERIALIZER.register(eventBus);
    }

}
