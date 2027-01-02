package net.hootowlme.burgermod.datagen;

import net.hootowlme.burgermod.BurgerMod;
import net.hootowlme.burgermod.datagen.loot.ModBlockLootTables;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.concurrent.CompletableFuture;

@EventBusSubscriber(modid = BurgerMod.MOD_ID, bus = EventBusSubscriber.Bus.MOD)
public class DataGenerators {

        @SubscribeEvent
        public static void gatherData(GatherDataEvent event){

            DataGenerator generator = event.getGenerator();
            PackOutput packOutput = generator.getPackOutput();
            ExistingFileHelper existingFileHelper = event.getExistingFileHelper();
            CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();

            if (event.includeServer()) {
                event.addProvider(new ModRecipeProvider(packOutput, lookupProvider));
                event.addProvider(ModLootTableProvider.create(packOutput, lookupProvider));
                ModBlockTagGenerator blockTagGenerator = event.addProvider(new ModBlockTagGenerator(packOutput, lookupProvider, existingFileHelper));
                event.addProvider(new ModItemTagGenerator(packOutput, lookupProvider, blockTagGenerator.contentsGetter(), existingFileHelper));
                event.addProvider(new ModGlobalLootModifiersProvider(packOutput, lookupProvider));
                event.addProvider(new ModPoiTypeTagsProvider(packOutput, lookupProvider, existingFileHelper));
                event.addProvider(new ModWorldGenProvider(packOutput, lookupProvider));
                event.addProvider(new ModEnchantmentProvider(packOutput, lookupProvider));
                event.addProvider(new ModJukeboxSongProvider(packOutput, lookupProvider));
            }

            if (event.includeClient()) {
                event.addProvider(new ModBlockStateProvider(packOutput, existingFileHelper));
                event.addProvider(new ModItemModelProvider(packOutput, existingFileHelper));
            }

        }

}
