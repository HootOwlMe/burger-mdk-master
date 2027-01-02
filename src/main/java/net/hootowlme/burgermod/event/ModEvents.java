package net.hootowlme.burgermod.event;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.hootowlme.burgermod.BurgerMod;
import net.hootowlme.burgermod.enchantment.ModEnchantments;
import net.hootowlme.burgermod.item.ModItems;
import net.hootowlme.burgermod.villager.ModVillagers;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.EnchantedBookItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.EnchantmentInstance;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.trading.ItemCost;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.entity.npc.VillagerTrades;
import net.minecraft.server.level.ServerLevel;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.entity.player.AttackEntityEvent;
import net.neoforged.neoforge.event.village.VillagerTradesEvent;
import net.neoforged.neoforge.event.village.WandererTradesEvent;

import java.util.List;

@EventBusSubscriber(modid = BurgerMod.MOD_ID)
public class ModEvents {


    @SubscribeEvent
    public static void addCustomTrades(VillagerTradesEvent event){

        if(event.getType() == VillagerProfession.TOOLSMITH) {
            Int2ObjectMap<List<VillagerTrades.ItemListing>> trades = event.getTrades();

            trades.get(2).add((pTrader, pRandom) -> new MerchantOffer(

                    new ItemCost(Items.BREAD, 2),
                    new ItemStack(ModItems.BURGER.get(),2),
                    15,100, 0.02f));

        }

        if(event.getType() == VillagerProfession.WEAPONSMITH) {
            Int2ObjectMap<List<VillagerTrades.ItemListing>> trades = event.getTrades();

            trades.get(1).add((pTrader, pRandom) -> new MerchantOffer(

                    new ItemCost(ModItems.BURGER.get(), 1),
                    new ItemStack(Items.DIAMOND,5),
                    10,8, 0.02f));

        }

        if(event.getType() == VillagerProfession.LIBRARIAN) {
            Int2ObjectMap<List<VillagerTrades.ItemListing>> trades = event.getTrades();

            trades.get(5).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemCost(Items.EMERALD, 12),
                    EnchantedBookItem.createForEnchantment(new EnchantmentInstance(vanillaEnchantment(pTrader, Enchantments.UNBREAKING),5)),
                    5,20, 0.02f));
        }

        if(event.getType() == ModVillagers.BURGER_MASTER.get()) {
            Int2ObjectMap<List<VillagerTrades.ItemListing>> trades = event.getTrades();

            ItemStack burger = new ItemStack(ModItems.BURGER.get(),2);
            ItemStack dirt = new ItemStack(Items.DIRT,2);

            trades.get(1).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemCost(ModItems.BURGER.get(), 64),
                    EnchantedBookItem.createForEnchantment(new EnchantmentInstance(vanillaEnchantment(pTrader, Enchantments.MENDING),3)),
                    5,20, 0.02f));
            trades.get(2).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemCost(ModItems.BURGER.get(), 64),
                    EnchantedBookItem.createForEnchantment(new EnchantmentInstance(vanillaEnchantment(pTrader, Enchantments.SHARPNESS),10)),
                    5,20, 0.02f));
            trades.get(3).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemCost(ModItems.BURGER.get(), 64),
                    EnchantedBookItem.createForEnchantment(new EnchantmentInstance(vanillaEnchantment(pTrader, Enchantments.PROTECTION),10)),
                    5,20, 0.02f));
            trades.get(4).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemCost(ModItems.BURGER.get(), 64),
                    dirt,
                    5,20, 0.02f));
            trades.get(5).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemCost(ModItems.BURGER.get(), 1),
                    burger, 99999999,20, 0.02f));
        }
    }


    @SubscribeEvent
    public static void addCustomWanderingTrades(WandererTradesEvent event){

        List<VillagerTrades.ItemListing> genericTrades = event.getGenericTrades();
        List<VillagerTrades.ItemListing> rareTrades = event.getRareTrades();

        genericTrades.add((pTrader, pRandom) -> new MerchantOffer(
           new ItemCost(Items.EMERALD, 5),
           new ItemStack(ModItems.FRIES.get(), 16),
                10, 50, 0.2f));

    }

    private static Holder<net.minecraft.world.item.enchantment.Enchantment> vanillaEnchantment(net.minecraft.world.entity.Entity pTrader, ResourceKey<net.minecraft.world.item.enchantment.Enchantment> key) {
        return pTrader.level().registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(key);
    }

    // Lightning Striker used to live in Enchantment#doPostAttack, which no longer
    // exists in 1.21.1 (enchantments are data-driven records). Re-implement it
    // here: when a player with a Lightning Striker helmet attacks, strike the
    // target with one (level 1) or two (level 2) lightning bolts.
    @SubscribeEvent
    public static void onAttackEntity(AttackEntityEvent event) {
        Player player = event.getEntity();
        Entity target = event.getTarget();
        if (player.level().isClientSide() || !(player.level() instanceof ServerLevel serverLevel)) {
            return;
        }
        int level = ModEnchantments.getLevel(player.level(), ModEnchantments.LIGHTNING_STRIKER, player);
        if (level <= 0) {
            return;
        }
        for (int i = 0; i < level; i++) {
            EntityType.LIGHTNING_BOLT.spawn(serverLevel, target.blockPosition(), MobSpawnType.TRIGGERED);
        }
    }


}
