package net.hootowlme.burgermod.block;

import net.hootowlme.burgermod.BurgerMod;
import net.hootowlme.burgermod.block.custom.*;
import net.hootowlme.burgermod.item.ModItems;
import net.hootowlme.burgermod.sound.ModSounds;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModBlocks {

    //YOU NEED TO FILL IN ALL:
    // datagen -> loot -> ModBlockLootTables
    // ModBlockStateProvider
    // ModCreativeModeTabs
    // lang -> en_us
    // textures -> block
    // ModBlockTagGenerator
    // ModItemModelProvider (if needed)

    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(BuiltInRegistries.BLOCK, BurgerMod.MOD_ID);

    public static final DeferredHolder<Block, Block> BURGER_BLOCK = registerBlock("burger_block",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.HAY_BLOCK).sound(ModSounds.BURGER_BLOCK_SOUNDS)));

    public static final DeferredHolder<Block, Block> WHITE_BLOCK = registerBlock("white_block",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK)));

    public static final DeferredHolder<Block, Block> FLOOR_BLOCK = registerBlock("restaurant_floor",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK)));

    public static final DeferredHolder<Block, Block> BURGER_SOUND = registerBlock("burger_sound",
            () -> new BurgerSoundBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).sound(ModSounds.BURGER_BLOCK_SOUNDS)));

    public static final DeferredHolder<Block, Block> BURGER_ORE = registerBlock("burger_ore",
            () -> new DropExperienceBlock(UniformInt.of(1, 9999), BlockBehaviour.Properties.ofFullCopy(Blocks.LAPIS_ORE).sound(ModSounds.BURGER_BLOCK_SOUNDS)
                    .strength(1f).requiresCorrectToolForDrops()));

    public static final DeferredHolder<Block, Block> RESTAURANT_LOW = registerBlock("restaurant_low",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK)));


    public static final DeferredHolder<Block, Block> BLACK_BLOCK = registerBlock("black_block",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.HAY_BLOCK).sound(SoundType.STONE)));

    public static final DeferredHolder<Block, Block> BLACK_FENCE = registerBlock("black_fence",
            () -> new FenceBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.HAY_BLOCK).sound(SoundType.STONE)));

    public static final DeferredHolder<Block, Block> AIR_WALK_BLOCK = registerBlock("air_walk_block",
            () -> new AirWalkBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).noOcclusion()));

    public static final DeferredHolder<Block, Block> BURGER_CROP = BLOCKS.register("burger_crop",
            () -> new BurgerCropBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHEAT).sound(SoundType.STONE).noOcclusion().noCollission()));

    public static final DeferredHolder<Block, Block> TALL_BURGER_CROP = BLOCKS.register("tall_burger_crop",
            () -> new TallBurgerCropBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHEAT).sound(SoundType.STONE).noOcclusion().noCollission()));


    public static final DeferredHolder<Block, Block> RESTAURANT_CEILING = registerBlock("restaurant_ceiling",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK)));

    public static final DeferredHolder<Block, Block> RESTAURANT_TOP = registerBlock("restaurant_top",
            () -> new StairBlock(ModBlocks.RESTAURANT_LOW.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_STAIRS)));

    public static final DeferredHolder<Block, Block> BURGER_STAIRS = registerBlock("burger_stairs",
           () -> new StairBlock(ModBlocks.BURGER_BLOCK.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_STAIRS).sound(SoundType.SLIME_BLOCK)));

    public static final DeferredHolder<Block, Block> RED_STAIRS = registerBlock("red_stairs",
            () -> new StairBlock(ModBlocks.RESTAURANT_LOW.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_STAIRS)));

    public static final DeferredHolder<Block, Block> BURGER_BUTTON = registerBlock("burger_button",
            () -> new ButtonBlock(BlockSetType.OAK, 20, BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BUTTON).sound(SoundType.SLIME_BLOCK)));

    public static final DeferredHolder<Block, Block> BURGER_SLAB = registerBlock("burger_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.HAY_BLOCK).sound(ModSounds.BURGER_BLOCK_SOUNDS)));

    public static final DeferredHolder<Block, Block> BURGER_WALL = registerBlock("burger_wall",
            () -> new WallBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.HAY_BLOCK).sound(ModSounds.BURGER_BLOCK_SOUNDS)));

    public static final DeferredHolder<Block, Block> BURGER_PRESSURE_PLATE = registerBlock("burger_pressure_plate",
            () -> new PressurePlateBlock(BlockSetType.OAK, BlockBehaviour.Properties.ofFullCopy(Blocks.HAY_BLOCK).sound(ModSounds.BURGER_BLOCK_SOUNDS)));

    public static final DeferredHolder<Block, Block> WHITE_PRESSURE_PLATE = registerBlock("white_pressure_plate",
            () -> new PressurePlateBlock(BlockSetType.GOLD, BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK)));

    public static final DeferredHolder<Block, Block> BURGER_FENCE = registerBlock("burger_fence",
            () -> new FenceBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.HAY_BLOCK).sound(ModSounds.BURGER_BLOCK_SOUNDS)));

    public static final DeferredHolder<Block, Block> BURGER_FENCE_GATE = registerBlock("burger_fence_gate",
            () -> new FenceGateBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.HAY_BLOCK).sound(ModSounds.BURGER_BLOCK_SOUNDS), SoundEvents.LLAMA_EAT, SoundEvents.LLAMA_SPIT));

    public static final DeferredHolder<Block, Block> BURGER_DOOR = registerBlock("burger_door",
            () -> new DoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.ofFullCopy(Blocks.HAY_BLOCK).sound(ModSounds.BURGER_BLOCK_SOUNDS).noOcclusion()));

    public static final DeferredHolder<Block, Block> BURGER_TRAPDOOR = registerBlock("burger_trapdoor",
            () -> new TrapDoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.ofFullCopy(Blocks.HAY_BLOCK).sound(ModSounds.BURGER_BLOCK_SOUNDS).noOcclusion()));

    public static final DeferredHolder<Block, Block> ADVANCED_ANVIL = registerBlock("advanced_anvil",
            () -> new AdvancedAnvilBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ANVIL).noOcclusion()));



    public static final DeferredHolder<Block, Block> BURGER_FLOWER = registerBlock("burger_flower",
            () -> new FlowerBlock(MobEffects.SATURATION, 5,
                    BlockBehaviour.Properties.ofFullCopy(Blocks.POPPY).sound(SoundType.SOUL_SAND).noOcclusion().noCollission()));

    public static final DeferredHolder<Block, Block> POTTED_BURGER_FLOWER = BLOCKS.register("potted_burger_flower",
            () -> new FlowerPotBlock(() -> (FlowerPotBlock) Blocks.FLOWER_POT, ModBlocks.BURGER_FLOWER,
                    BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_POPPY).sound(SoundType.SOUL_SAND).noOcclusion()));



    public static void register(IEventBus eventBus){
        BLOCKS.register(eventBus);
    }

    private static <T extends Block> DeferredHolder<Block, T> registerBlock(String name, Supplier<T> block){

        DeferredHolder<Block, T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;

    }

    private static <T extends Block> DeferredHolder<Item, BlockItem> registerBlockItem(String name, DeferredHolder<Block, T> block){

        return ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));

    }




}
