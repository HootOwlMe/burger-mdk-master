package net.hootowlme.burgermod;

import com.mojang.logging.LogUtils;
import net.hootowlme.burgermod.block.ModBlocks;
import net.hootowlme.burgermod.block.entity.ModBlockEntities;
import net.hootowlme.burgermod.enchantment.ModEnchantments;
import net.hootowlme.burgermod.entity.ModEntities;
import net.hootowlme.burgermod.entity.client.LivingBurgerRenderer;
import net.hootowlme.burgermod.entity.client.SlendermanRenderer;
import net.hootowlme.burgermod.item.ModArmorMaterials;
import net.hootowlme.burgermod.item.ModCreativeModeTabs;
import net.hootowlme.burgermod.item.ModItems;
import net.hootowlme.burgermod.loot.ModLootModifiers;
import net.hootowlme.burgermod.recipe.ModRecipes;
import net.hootowlme.burgermod.screen.AdvancedAnvilScreen;
import net.hootowlme.burgermod.screen.ModMenuTypes;
import net.hootowlme.burgermod.sound.ModSounds;
import net.hootowlme.burgermod.villager.ModVillagers;

import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FlowerPotBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.furnace.FurnaceFuelBurnTimeEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import org.slf4j.Logger;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(BurgerMod.MOD_ID)
public class BurgerMod {

    public static final String MOD_ID = "burgermod";
    private static final Logger LOGGER = LogUtils.getLogger();

    public BurgerMod(IEventBus modEventBus) {

        ModCreativeModeTabs.register(modEventBus);

        ModItems.register(modEventBus);
        ModBlocks.register(modEventBus);
        ModLootModifiers.register(modEventBus);

        modEventBus.addListener(this::commonSetup);
        NeoForge.EVENT_BUS.register(this);
        modEventBus.addListener(this::addCreative);
        modEventBus.addListener(this::registerCapabilities);
        ModVillagers.register(modEventBus);
        ModSounds.register(modEventBus);
        ModEntities.register(modEventBus);
        // Enchantments are datapack-loaded: generated as JSON by ModEnchantmentProvider, no registration here.
        ModBlockEntities.register(modEventBus);
        ModMenuTypes.register(modEventBus);
        ModArmorMaterials.register(modEventBus);
        ModRecipes.register(modEventBus);

        //ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    AttributeModifier burgerGravityDown = new AttributeModifier(ResourceLocation.fromNamespaceAndPath(MOD_ID, "burger_gravity_down"), -0.04, AttributeModifier.Operation.ADD_VALUE);
    AttributeModifier burgerGravityUp = new AttributeModifier(ResourceLocation.fromNamespaceAndPath(MOD_ID, "burger_gravity_up"), 0.04, AttributeModifier.Operation.ADD_VALUE);
    AttributeModifier blockReachDown = new AttributeModifier(ResourceLocation.fromNamespaceAndPath(MOD_ID, "block_reach_down"), -150, AttributeModifier.Operation.ADD_VALUE);
    AttributeModifier blockReachUp = new AttributeModifier(ResourceLocation.fromNamespaceAndPath(MOD_ID, "block_reach_up"), 150, AttributeModifier.Operation.ADD_VALUE);
    @SubscribeEvent
    public void PlayerTickEvent(PlayerTickEvent.Pre event){

        Player player = event.getEntity();

        if (!player.level().isClientSide()){

            boolean holdingBurgerSword = (player.getMainHandItem().getItem() == ModItems.BURGER_SWORD.get());


            if(holdingBurgerSword){
                if(!player.getAttribute(Attributes.BLOCK_INTERACTION_RANGE).hasModifier(blockReachUp.id())){
                    player.getAttribute(Attributes.BLOCK_INTERACTION_RANGE).addTransientModifier(blockReachUp);
                }
            }else{
                if(player.getAttribute(Attributes.BLOCK_INTERACTION_RANGE).hasModifier(blockReachUp.id())){
                    player.getAttribute(Attributes.BLOCK_INTERACTION_RANGE).removeModifier(blockReachUp.id());
                }
            }




            BlockState blockStateUnderPlayer = player.level().getBlockState(new BlockPos((int)player.getX(),(int)player.getY()-1,(int)player.getZ()));
            Block blockUnderPlayer = blockStateUnderPlayer.getBlock();
            boolean wearingBurgerSet = (
                    (player.getInventory().getArmor(2).getItem() == ModItems.BURGER_CHESTPLATE.get())
                            && (player.getInventory().getArmor(1).getItem() == ModItems.BURGER_LEGGINGS.get())
                            && (player.getInventory().getArmor(0).getItem() == ModItems.BURGER_BOOTS.get())
                            && (player.getInventory().getArmor(3).getItem() == ModItems.BURGER_HELMET.get()));

            if(wearingBurgerSet){
                if(!player.getAttribute(Attributes.GRAVITY).hasModifier(burgerGravityDown.id())){
                    player.getAttribute(Attributes.GRAVITY).addTransientModifier(burgerGravityDown);
                }
            }else{
                if(player.getAttribute(Attributes.GRAVITY).hasModifier(burgerGravityDown.id())){
                    player.getAttribute(Attributes.GRAVITY).removeModifier(burgerGravityDown.id());
                }
            }



        }

        // Air Walker placement must be server-only. Running it on the client too
        // predicts a block that the server may never place (crouch/position sync),
        // and nothing ever removes a client-predicted block — scheduled ticks only
        // fire server-side — so the client is left with ghost blocks that never expire.
        // The client renders only what the server places/removes via block-update packets.
        if (player.level().isClientSide()) {
            return;
        }

        BlockState blockStateUnderPlayer = player.level().getBlockState(new BlockPos((int)player.getX(),(int)player.getY()-1,(int)player.getZ()));
        BlockState blockState2UnderPlayer = player.level().getBlockState(new BlockPos((int)player.getX(),(int)player.getY()-2,(int)player.getZ()));
        BlockState blockState3UnderPlayer = player.level().getBlockState(new BlockPos((int)player.getX(),(int)player.getY()-3,(int)player.getZ()));
        Block blockUnderPlayer = blockStateUnderPlayer.getBlock();
        Block block2UnderPlayer = blockState2UnderPlayer.getBlock();
        Block block3UnderPlayer = blockState2UnderPlayer.getBlock();
        BlockPos location = player.blockPosition();
        if(ModEnchantments.getLevel(player.level(), ModEnchantments.AIR_WALKER, player) > 0){

            boolean airUnderPlayer = (blockUnderPlayer == Blocks.AIR) || (blockUnderPlayer == Blocks.CAVE_AIR) || (blockUnderPlayer == Blocks.VOID_AIR);
            boolean air2UnderPlayer = (block2UnderPlayer == Blocks.AIR) || (block2UnderPlayer == Blocks.CAVE_AIR) || (block2UnderPlayer == Blocks.VOID_AIR);
            boolean airWalkUnderPlayer = blockUnderPlayer == ModBlocks.AIR_WALK_BLOCK.get();
            boolean airWalk2UnderPlayer = (block2UnderPlayer == ModBlocks.AIR_WALK_BLOCK.get());
            boolean airAroundPlayer1 =
                    (player.level().getBlockState(new BlockPos((int)player.getX()-1,(int)player.getY()-1,(int)player.getZ())).is(ModBlocks.AIR_WALK_BLOCK.get())
                            || player.level().getBlockState(new BlockPos((int)player.getX()-1,(int)player.getY()-1,(int)player.getZ())).is(Blocks.AIR)
                            || player.level().getBlockState(new BlockPos((int)player.getX()-1,(int)player.getY()-1,(int)player.getZ())).is(Blocks.CAVE_AIR)
                            || player.level().getBlockState(new BlockPos((int)player.getX()-1,(int)player.getY()-1,(int)player.getZ())).is(Blocks.VOID_AIR));

            boolean airAroundPlayer2 =
                    (player.level().getBlockState(new BlockPos((int)player.getX()+1,(int)player.getY()-1,(int)player.getZ())).is(ModBlocks.AIR_WALK_BLOCK.get())
                    || player.level().getBlockState(new BlockPos((int)player.getX()+1,(int)player.getY()-1,(int)player.getZ())).is(Blocks.AIR)
                    || player.level().getBlockState(new BlockPos((int)player.getX()+1,(int)player.getY()-1,(int)player.getZ())).is(Blocks.CAVE_AIR)
                    || player.level().getBlockState(new BlockPos((int)player.getX()+1,(int)player.getY()-1,(int)player.getZ())).is(Blocks.VOID_AIR));

            boolean airAroundPlayer3 =
                    (player.level().getBlockState(new BlockPos((int)player.getX(),(int)player.getY()-1,(int)player.getZ()+1)).is(ModBlocks.AIR_WALK_BLOCK.get())
                    || player.level().getBlockState(new BlockPos((int)player.getX(),(int)player.getY()-1,(int)player.getZ()+1)).is(Blocks.AIR)
                    || player.level().getBlockState(new BlockPos((int)player.getX(),(int)player.getY()-1,(int)player.getZ()+1)).is(Blocks.VOID_AIR)
                    || player.level().getBlockState(new BlockPos((int)player.getX(),(int)player.getY()-1,(int)player.getZ()+1)).is(Blocks.CAVE_AIR));

            boolean airAroundPlayer4 =
                    (player.level().getBlockState(new BlockPos((int)player.getX(),(int)player.getY()-1,(int)player.getZ()-1)).is(ModBlocks.AIR_WALK_BLOCK.get())
                            || player.level().getBlockState(new BlockPos((int)player.getX(),(int)player.getY()-1,(int)player.getZ()-1)).is(Blocks.AIR)
                            || player.level().getBlockState(new BlockPos((int)player.getX(),(int)player.getY()-1,(int)player.getZ()-1)).is(Blocks.CAVE_AIR)
                            || player.level().getBlockState(new BlockPos((int)player.getX(),(int)player.getY()-1,(int)player.getZ()-1)).is(Blocks.VOID_AIR));

            boolean airAroundPlayer5 =
                    (player.level().getBlockState(new BlockPos((int)player.getX()-1,(int)player.getY()-1,(int)player.getZ()-1)).is(ModBlocks.AIR_WALK_BLOCK.get())
                            || player.level().getBlockState(new BlockPos((int)player.getX()-1,(int)player.getY()-1,(int)player.getZ()-1)).is(Blocks.AIR)
                            || player.level().getBlockState(new BlockPos((int)player.getX()-1,(int)player.getY()-1,(int)player.getZ()-1)).is(Blocks.CAVE_AIR)
                            || player.level().getBlockState(new BlockPos((int)player.getX()-1,(int)player.getY()-1,(int)player.getZ()-1)).is(Blocks.VOID_AIR));

            boolean airAroundPlayer6 =
                    (player.level().getBlockState(new BlockPos((int)player.getX()+1,(int)player.getY()-1,(int)player.getZ()+1)).is(ModBlocks.AIR_WALK_BLOCK.get())
                            || player.level().getBlockState(new BlockPos((int)player.getX()+1,(int)player.getY()-1,(int)player.getZ()+1)).is(Blocks.AIR)
                            || player.level().getBlockState(new BlockPos((int)player.getX()+1,(int)player.getY()-1,(int)player.getZ()+1)).is(Blocks.CAVE_AIR)
                            || player.level().getBlockState(new BlockPos((int)player.getX()+1,(int)player.getY()-1,(int)player.getZ()+1)).is(Blocks.VOID_AIR));

            boolean airAroundPlayer7 =
                    (player.level().getBlockState(new BlockPos((int)player.getX()-1,(int)player.getY()-1,(int)player.getZ()+1)).is(ModBlocks.AIR_WALK_BLOCK.get())
                            || player.level().getBlockState(new BlockPos((int)player.getX()-1,(int)player.getY()-1,(int)player.getZ()+1)).is(Blocks.VOID_AIR)
                            || player.level().getBlockState(new BlockPos((int)player.getX()-1,(int)player.getY()-1,(int)player.getZ()+1)).is(Blocks.CAVE_AIR)
                            || player.level().getBlockState(new BlockPos((int)player.getX()-1,(int)player.getY()-1,(int)player.getZ()+1)).is(Blocks.AIR));

            boolean airAroundPlayer8 =
                    (player.level().getBlockState(new BlockPos((int)player.getX()+1,(int)player.getY()-1,(int)player.getZ()-1)).is(ModBlocks.AIR_WALK_BLOCK.get())
                            || player.level().getBlockState(new BlockPos((int)player.getX()+1,(int)player.getY()-1,(int)player.getZ()-1)).is(Blocks.CAVE_AIR)
                            || player.level().getBlockState(new BlockPos((int)player.getX()+1,(int)player.getY()-1,(int)player.getZ()-1)).is(Blocks.VOID_AIR)
                            || player.level().getBlockState(new BlockPos((int)player.getX()+1,(int)player.getY()-1,(int)player.getZ()-1)).is(Blocks.AIR));

            boolean noBlocksAroundPlayer = airAroundPlayer1 && airAroundPlayer2 && airAroundPlayer3 && airAroundPlayer4 && airAroundPlayer5 && airAroundPlayer6 && airAroundPlayer8 && airAroundPlayer7;
            if(player.isCrouching()){
                if(!player.isFallFlying()){
                    if((airUnderPlayer && air2UnderPlayer) || (airWalkUnderPlayer && air2UnderPlayer) || (airWalkUnderPlayer && airWalk2UnderPlayer) || (airUnderPlayer && airWalk2UnderPlayer)){
                        if(noBlocksAroundPlayer){
                            if(ModEnchantments.getLevel(player.level(), ModEnchantments.AIR_WALKER, player) > 1){
                                player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED,2,5, true,false,false));
                            }
                            player.level().setBlock(location.below(), ModBlocks.AIR_WALK_BLOCK.get().defaultBlockState(), Block.UPDATE_ALL);
                        }
                    }
                }
            }
        }
    }

    @SubscribeEvent
    public void onFuelBurnTime(FurnaceFuelBurnTimeEvent event) {
        if (event.getItemStack().is(ModItems.GREASE.get())) {
            event.setBurnTime(800);
        }
    }

    public void registerCapabilities(RegisterCapabilitiesEvent event) {
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, ModBlockEntities.ADVANCED_ANVIL_BE.get(),
                (blockEntity, side) -> blockEntity.getItemHandler());
    }




    private void commonSetup(final FMLCommonSetupEvent event) {

        event.enqueueWork(() -> {
            ((FlowerPotBlock) Blocks.FLOWER_POT).addPlant(ModBlocks.BURGER_FLOWER.getId(), ModBlocks.BURGER_FLOWER);
        });

    }

    // Add the example items to the ingredients tab (registered on the mod bus in the constructor)
    public void addCreative(BuildCreativeModeTabContentsEvent event) {

        if(event.getTabKey() == CreativeModeTabs.INGREDIENTS){
            event.accept(ModItems.BURGER.get());
            event.accept(ModItems.FRIES.get());
        }
    }

    // You can use SubscribeEvent and let the Event Bus discover methods like this
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {

    }

    // EventBusSubscriber static methods for client setup
    @EventBusSubscriber(modid = MOD_ID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event){
            EntityRenderers.register(ModEntities.LIVING_BURGER.get(), LivingBurgerRenderer::new);
            EntityRenderers.register(ModEntities.SLENDERMAN.get(), SlendermanRenderer::new);
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.AIR_WALK_BLOCK.get(), RenderType.translucent());
        }

        @SubscribeEvent
        public static void registerMenuScreens(RegisterMenuScreensEvent event) {
            event.register(ModMenuTypes.ADVANCED_ANVIL_MENU.get(), AdvancedAnvilScreen::new);
        }
    }
}
