package net.hootowlme.burgermod.item;

import net.hootowlme.burgermod.BurgerMod;
import net.hootowlme.burgermod.block.ModBlocks;
import net.hootowlme.burgermod.entity.ModEntities;
import net.hootowlme.burgermod.item.custom.BurgerArmor;
import net.hootowlme.burgermod.item.custom.BurgerDetectorItem;
import net.hootowlme.burgermod.item.custom.BurgerSwordItem;
import net.hootowlme.burgermod.item.custom.FuelItem;
import net.hootowlme.burgermod.util.ModTags;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.*;
import net.minecraft.world.item.JukeboxPlayable;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.awt.*;
import java.util.List;

public class ModItems {


    /*

    You need to do stuff:
    - Here (ModItems)
    - ModItemModelProvider
    - lang -> en_us
    - textures -> item
    - ModCreativeModeTabs
    - ModItemTagGenerator (if desired)
    - ModRecipeProvider (if desired)
    - ModFood (if desired)
    - ModTags (if desired, rarely)


     */



    public static final DeferredRegister<Item> ITEMS = DeferredRegister.createItems(BurgerMod.MOD_ID);

    // Jukebox songs are datapack-loaded (like enchantments), so this is a
    // ResourceKey only: the song itself is generated as JSON by
    // ModJukeboxSongProvider. A DeferredRegister<JukeboxSong> would never
    // fire RegisterEvent and would silently register nothing.
    public static final net.minecraft.resources.ResourceKey<net.minecraft.world.item.JukeboxSong> SCHEMING_WEASEL_SONG =
            net.minecraft.resources.ResourceKey.create(Registries.JUKEBOX_SONG,
                    net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(BurgerMod.MOD_ID, "scheming_weasel_disc"));

    public static final DeferredHolder<Item, Item> BURGER = ITEMS.register("burger",() -> new Item(new Item.Properties().food(ModFoods.BURGER)));
    public static final DeferredHolder<Item, Item> BURGER_VEGETARIAN = ITEMS.register("vegetarian_burger",() -> new Item(new Item.Properties().food(ModFoods.BURGER_VEGETARIAN)));
    public static final DeferredHolder<Item, Item> BURGER_METAL = ITEMS.register("metal_burger",() -> new Item(new Item.Properties().food(ModFoods.BURGER_METAL)));
    public static final DeferredHolder<Item, Item> BURGER_HEALTHY = ITEMS.register("healthy_burger",() -> new Item(new Item.Properties().food(ModFoods.BURGER_HEALTHY)));
    public static final DeferredHolder<Item, Item> BURGER_OP = ITEMS.register("op_burger",() -> new Item(new Item.Properties().food(ModFoods.BURGER_OP)));

    public static final DeferredHolder<Item, Item> BURGER_PICKAXE = ITEMS.register("burger_pickaxe",() -> new PickaxeItem(ModToolTiers.BURGER, new Item.Properties().attributes(DiggerItem.createAttributes(ModToolTiers.BURGER, 3, 1.2F))));
    public static final DeferredHolder<Item, Item> BURGER_SHOVEL = ITEMS.register("burger_shovel",() -> new ShovelItem(ModToolTiers.BURGER, new Item.Properties().attributes(DiggerItem.createAttributes(ModToolTiers.BURGER, 3, 1.5F))));
    public static final DeferredHolder<Item, Item> BURGER_AXE = ITEMS.register("burger_axe",() -> new AxeItem(ModToolTiers.BURGER, new Item.Properties().attributes(DiggerItem.createAttributes(ModToolTiers.BURGER, 10, 1.2F))));
    public static final DeferredHolder<Item, Item> BURGER_HOE = ITEMS.register("burger_hoe",() -> new HoeItem(ModToolTiers.BURGER, new Item.Properties().attributes(DiggerItem.createAttributes(ModToolTiers.BURGER, 5, 99F))));

    //public static final DeferredHolder<Item, Item> THROWABLE_BURGER = ITEMS.register("throwable_burger",() -> new ThrowableBurger(new Item.Properties()));

    public static final DeferredHolder<Item, Item> BURGER_DETECTOR = ITEMS.register("burger_detector",() -> new BurgerDetectorItem(new Item.Properties().durability(6969)));

    public static final DeferredHolder<Item, Item> GREASE = ITEMS.register("grease",()-> new FuelItem(new Item.Properties()));

    public static final DeferredHolder<Item, Item> LIVING_BURGER_SPAWN_EGG = ITEMS.register("living_burger_spawn_egg",()-> new DeferredSpawnEggItem(ModEntities.LIVING_BURGER,Color.ORANGE.getRGB(),Color.RED.getRGB(), new Item.Properties()));
    public static final DeferredHolder<Item, Item> SLENDERMAN_SPAWN_EGG = ITEMS.register("slenderman_spawn_egg",()-> new DeferredSpawnEggItem(ModEntities.SLENDERMAN, Color.BLACK.getRGB(),Color.WHITE.getRGB(), new Item.Properties()));


    public static final DeferredHolder<Item, Item> BURGER_SEEDS = ITEMS.register("burger_seeds",()-> new ItemNameBlockItem(ModBlocks.BURGER_CROP.get(), new Item.Properties()));
    public static final DeferredHolder<Item, Item> TALL_BURGER_SEEDS = ITEMS.register("tall_burger_seeds",()-> new ItemNameBlockItem(ModBlocks.TALL_BURGER_CROP.get(), new Item.Properties()));

    public static final DeferredHolder<Item, Item> FRIES = ITEMS.register("fries",() -> new Item(new Item.Properties().food(ModFoods.FRIES)));

    public static final DeferredHolder<Item, Item> SCHEMING_WEASEL_DISC = ITEMS.register("scheming_weasel_disc",() -> new Item(new Item.Properties()
            .component(DataComponents.JUKEBOX_PLAYABLE, new JukeboxPlayable(new net.minecraft.world.item.EitherHolder<>(SCHEMING_WEASEL_SONG), true))
            .stacksTo(1)));

    public static final DeferredHolder<Item, Item> BURGER_SWORD = ITEMS.register("burger_sword",() -> new BurgerSwordItem(Tiers.NETHERITE, new Item.Properties().attributes(SwordItem.createAttributes(Tiers.NETHERITE, 14, 2.5F)).durability(420).fireResistant()));

    public static final DeferredHolder<Item, Item> BURGER_CHESTPLATE = ITEMS.register("burger_chestplate",() -> new BurgerArmor(ModArmorMaterials.BURGER,ArmorItem.Type.CHESTPLATE,new Item.Properties().durability(4200)));
    public static final DeferredHolder<Item, Item> BURGER_HELMET = ITEMS.register("burger_helmet",() -> new BurgerArmor(ModArmorMaterials.BURGER,ArmorItem.Type.HELMET,new Item.Properties().durability(4200)));
    public static final DeferredHolder<Item, Item> BURGER_BOOTS = ITEMS.register("burger_boots",() -> new BurgerArmor(ModArmorMaterials.BURGER,ArmorItem.Type.BOOTS,new Item.Properties().durability(4200)));
    public static final DeferredHolder<Item, Item> BURGER_LEGGINGS = ITEMS.register("burger_leggings",() -> new BurgerArmor(ModArmorMaterials.BURGER,ArmorItem.Type.LEGGINGS,new Item.Properties().durability(4200)));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }



}
