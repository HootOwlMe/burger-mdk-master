package net.hootowlme.burgermod.worldgen;

import net.hootowlme.burgermod.BurgerMod;
import net.hootowlme.burgermod.entity.ModEntities;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.MobSpawnSettings;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.common.world.BiomeModifiers;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.List;

public class ModBiomeModifiers {

    public static final ResourceKey<BiomeModifier> ADD_BURGER_ORE = registerKey("add_burger_ore");
    public static final ResourceKey<BiomeModifier> ADD_END_BURGER_ORE = registerKey("add_end_burger_ore");
    public static final ResourceKey<BiomeModifier> ADD_LIVING_BURGER_SPAWN = registerKey("add_living_burger_spawn");
    public static final ResourceKey<BiomeModifier> ADD_LIVING_BURGER_SPAWN1 = registerKey("add_living_burger_spawn_one");
    public static final ResourceKey<BiomeModifier> ADD_LIVING_BURGER_SPAWN2 = registerKey("add_living_burger_spawn_two");


    public static final ResourceKey<BiomeModifier> ADD_SLENDERMAN = registerKey("add_slenderman");



    public static void bootstrap(BootstrapContext<BiomeModifier> context){
        var placedFeatures = context.lookup(Registries.PLACED_FEATURE);

        var biomes = context.lookup(Registries.BIOME);


        MobSpawnSettings.SpawnerData livingBurgerSpawnData = new MobSpawnSettings.SpawnerData(ModEntities.LIVING_BURGER.get(),10,1,3);
        MobSpawnSettings.SpawnerData slendermanSpawnData = new MobSpawnSettings.SpawnerData(ModEntities.SLENDERMAN.get(),1,1,1);




        context.register(ADD_LIVING_BURGER_SPAWN1, new BiomeModifiers.AddSpawnsBiomeModifier(
                biomes.getOrThrow(BiomeTags.IS_FOREST), List.of(livingBurgerSpawnData)));

        context.register(ADD_LIVING_BURGER_SPAWN2, new BiomeModifiers.AddSpawnsBiomeModifier(
                biomes.getOrThrow(BiomeTags.IS_HILL), List.of(livingBurgerSpawnData)));

        context.register(ADD_LIVING_BURGER_SPAWN, new BiomeModifiers.AddSpawnsBiomeModifier(
                biomes.getOrThrow(BiomeTags.HAS_VILLAGE_PLAINS), List.of(livingBurgerSpawnData)));



        context.register(ADD_SLENDERMAN, new BiomeModifiers.AddSpawnsBiomeModifier(
                biomes.getOrThrow(BiomeTags.IS_FOREST), List.of(slendermanSpawnData)));

        context.register(ADD_BURGER_ORE, new BiomeModifiers.AddFeaturesBiomeModifier(
                biomes.getOrThrow(BiomeTags.IS_OVERWORLD),
                HolderSet.direct(placedFeatures.getOrThrow(ModPlaceFeatures.BURGER_ORE_PLACED_KEY)),
                GenerationStep.Decoration.UNDERGROUND_ORES));

        context.register(ADD_END_BURGER_ORE, new BiomeModifiers.AddFeaturesBiomeModifier(
                biomes.getOrThrow(BiomeTags.IS_END),
                HolderSet.direct(placedFeatures.getOrThrow(ModPlaceFeatures.END_BURGER_ORE_PLACED_KEY)),
                GenerationStep.Decoration.UNDERGROUND_ORES));

    }

    private static ResourceKey<BiomeModifier> registerKey(String name){
        return ResourceKey.create(NeoForgeRegistries.Keys.BIOME_MODIFIERS, ResourceLocation.fromNamespaceAndPath(BurgerMod.MOD_ID, name));
    }

}
