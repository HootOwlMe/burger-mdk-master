package net.hootowlme.burgermod.event;


import net.hootowlme.burgermod.BurgerMod;
import net.hootowlme.burgermod.entity.client.LivingBurgerModel;
import net.hootowlme.burgermod.entity.client.ModModelLayers;
import net.hootowlme.burgermod.entity.client.SlendermanModel;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@EventBusSubscriber(modid = BurgerMod.MOD_ID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ModEventBusClientEvents {

    @SubscribeEvent
    public static void registerLayer(EntityRenderersEvent.RegisterLayerDefinitions event){

        event.registerLayerDefinition(ModModelLayers.LIVING_BURGER_LAYER, LivingBurgerModel::createBodyLayer);
        event.registerLayerDefinition(ModModelLayers.SLENDERMAN_LAYER, SlendermanModel::createBodyLayer);

    }

}
