package net.hootowlme.burgermod.datagen;

import net.hootowlme.burgermod.BurgerMod;
import net.hootowlme.burgermod.block.ModBlocks;
import net.hootowlme.burgermod.item.ModItems;
import net.hootowlme.burgermod.loot.AddItemModifier;
import net.hootowlme.burgermod.loot.AddSusSandItemModifier;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.storage.loot.predicates.LootItemBlockStatePropertyCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.neoforged.neoforge.common.data.GlobalLootModifierProvider;
import net.neoforged.neoforge.common.loot.LootTableIdCondition;

import java.util.concurrent.CompletableFuture;

public class ModGlobalLootModifiersProvider extends GlobalLootModifierProvider {
    public ModGlobalLootModifiersProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, BurgerMod.MOD_ID);
    }

    @Override
    protected void start() {


        add("burger_block_from_netherite_block", new AddItemModifier(new LootItemCondition[] {
                LootItemBlockStatePropertyCondition.hasBlockStateProperties(Blocks.NETHERITE_BLOCK).build(),
                LootItemRandomChanceCondition.randomChance(0.5f).build()}
                , ModBlocks.BURGER_BLOCK.get().asItem()));


        add("burger_from_villager", new AddItemModifier(new LootItemCondition[] {
                LootTableIdCondition.builder(ResourceLocation.fromNamespaceAndPath("minecraft", "entities/villager")).build()},
                ModItems.BURGER.get()));


        add("burger_sword_from_end_city", new AddItemModifier(new LootItemCondition[] {
                LootTableIdCondition.builder(ResourceLocation.fromNamespaceAndPath("minecraft", "chests/end_city_treasure")).build(),
                LootItemRandomChanceCondition.randomChance(0.25f).build()},
                ModItems.BURGER_SWORD.get()));

        add("burger_ore_from_suspicious_sand", new AddSusSandItemModifier(new LootItemCondition[] {
                LootTableIdCondition.builder(ResourceLocation.fromNamespaceAndPath("minecraft", "archaeology/desert_pyramid")).build()},
                ModBlocks.BURGER_ORE.get().asItem()));

        add("burger_from_living_burger", new AddItemModifier(new LootItemCondition[] {
                LootTableIdCondition.builder(ResourceLocation.fromNamespaceAndPath(BurgerMod.MOD_ID, "entities/living_burger")).build()}, ModItems.BURGER.get()));

    }

}
