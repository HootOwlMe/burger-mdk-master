package net.hootowlme.burgermod.block.entity;

import net.hootowlme.burgermod.screen.AdvancedAnvilMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.Containers;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.*;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.ItemStackHandler;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.*;

public class AdvancedAnvilBlockEntity extends BlockEntity implements MenuProvider {

    private final ItemStackHandler itemHandler = new ItemStackHandler(4);

    private static int LEFT_INPUT_SLOT = 0;
    private static int RIGHT_INPUT_SLOT = 1;
    private static int OUTPUT_SLOT = 2;
    private static int COST_SLOT = 3;

    protected final ContainerData data;
    private int progress = 0;
    private int maxProgress = 1;

    public AdvancedAnvilBlockEntity(BlockPos pPos, BlockState pBlockState) {
        super(ModBlockEntities.ADVANCED_ANVIL_BE.get(), pPos, pBlockState);
        this.data = new ContainerData() {
            @Override
            public int get(int pIndex) {
                return switch (pIndex){
                  case 0 -> AdvancedAnvilBlockEntity.this.progress;
                  case 1 -> AdvancedAnvilBlockEntity.this.maxProgress;
                    default -> 0;
                };
            }

            @Override
            public void set(int i, int i1) {
                switch (i){
                    case 0 -> AdvancedAnvilBlockEntity.this.progress = i1;
                    case 1 -> AdvancedAnvilBlockEntity.this.maxProgress = i1;
                }
            }

            @Override
            public int getCount() {
                return 2;
            }
        };

    }

    public IItemHandler getItemHandler() {
        return itemHandler;
    }

    public void drops(){
        SimpleContainer inventory = new SimpleContainer(itemHandler.getSlots());
        for (int i = 0; i < itemHandler.getSlots(); i++){
            inventory.setItem(i, itemHandler.getStackInSlot(i));
        }
        Containers.dropContents(this.level, this.worldPosition, inventory);
    }


    @Override
    public Component getDisplayName() {
        return Component.translatable("block.burgermod.advanced_anvil");

    }

    @Nullable
    @Override
    public AbstractContainerMenu createMenu(int i, Inventory inventory, Player player) {
        return new AdvancedAnvilMenu(i,inventory,this,this.data);
    }


    @Override
    protected void saveAdditional(CompoundTag pTag, HolderLookup.Provider pRegistries) {
        pTag.put("inventory", itemHandler.serializeNBT(pRegistries));
        pTag.putInt("advanced_anvil_progress", progress);
        super.saveAdditional(pTag, pRegistries);
    }

    @Override
    protected void loadAdditional(CompoundTag pTag, HolderLookup.Provider pRegistries) {
        super.loadAdditional(pTag, pRegistries);
        itemHandler.deserializeNBT(pRegistries, pTag.getCompound("inventory"));
        progress = pTag.getInt("advanced_anvil_progress");
    }

    public void tick(Level pLevel, BlockPos pPos, BlockState pState) {

        if (pLevel.isClientSide()) {
            return;
        }

        if(hasRecipe()){
            increaseCraftingProgress();
            setChanged(pLevel, pPos, pState);
            if(progresssFinished()){
                craftItem();
                resetProgress();
            }
        }else{
            resetProgress();
        }

    }

    private void resetProgress() {
        progress = 0;
    }



    private void craftItem() {


        ItemStack leftInputItem = this.itemHandler.getStackInSlot(LEFT_INPUT_SLOT);
        ItemStack rightInputItem = this.itemHandler.getStackInSlot(RIGHT_INPUT_SLOT);
        ItemStack result = new ItemStack(this.itemHandler.getStackInSlot(LEFT_INPUT_SLOT).getItem(),1);

        if(leftInputItem.getDamageValue() > 0){
            result.setDamageValue(leftInputItem.getDamageValue());
        }

        if (!leftInputItem.is(Items.ENCHANTED_BOOK)){
            var trim = leftInputItem.getComponents().get(DataComponents.TRIM);
            if (trim != null){
                result.set(DataComponents.TRIM, trim);
            }
        }

        Map<Holder<Enchantment>, Integer> leftBookEnchants = new HashMap<>();
        if (leftInputItem.is(Items.ENCHANTED_BOOK)){
             leftBookEnchants = enchantmentMap(leftInputItem.getEnchantments());
        }

        Map<Holder<Enchantment>, Integer> rightBookEnchants = new HashMap<>();
        if (rightInputItem.is(Items.ENCHANTED_BOOK)){
            rightBookEnchants = enchantmentMap(rightInputItem.getEnchantments());
        }

        Map<Holder<Enchantment>, Integer> leftEnchants = enchantmentMap(leftInputItem.getEnchantments());
        Map<Holder<Enchantment>, Integer> rightEnchants = enchantmentMap(rightInputItem.getEnchantments());
        Map<Holder<Enchantment>, Integer> combinedMap1 = combineMaps(leftEnchants, rightEnchants);

        if (!leftBookEnchants.isEmpty()){
            combinedMap1 = combineMaps(combinedMap1,leftBookEnchants);
        }

        if (!rightBookEnchants.isEmpty()){
            combinedMap1 = combineMaps(combinedMap1,rightBookEnchants);
        }
        combinedMap1.forEach(result::enchant);

        if((!this.itemHandler.getStackInSlot(LEFT_INPUT_SLOT).isEmpty()) && (!this.itemHandler.getStackInSlot(RIGHT_INPUT_SLOT).isEmpty()) && (this.itemHandler.getStackInSlot(COST_SLOT).is(Items.EMERALD))){
            this.itemHandler.setStackInSlot(OUTPUT_SLOT, result);
            this.itemHandler.extractItem(LEFT_INPUT_SLOT,1,false);
            this.itemHandler.extractItem(RIGHT_INPUT_SLOT,1,false);
            this.itemHandler.extractItem(COST_SLOT,1,false);
        }


    }

    private static Map<Holder<Enchantment>, Integer> enchantmentMap(ItemEnchantments enchantments) {
        Map<Holder<Enchantment>, Integer> map = new HashMap<>();
        for (Holder<Enchantment> holder : enchantments.keySet()) {
            map.put(holder, enchantments.getLevel(holder));
        }
        return map;
    }

    public static Map<Holder<Enchantment>, Integer> combineMaps(Map<Holder<Enchantment>, Integer> map1, Map<Holder<Enchantment>, Integer> map2) {
        HashMap<Holder<Enchantment>, Integer> result = new HashMap<>();


        for (Map.Entry<Holder<Enchantment>, Integer> entry : map1.entrySet()) {
            result.put(entry.getKey(), entry.getValue());
        }


        for (Map.Entry<Holder<Enchantment>, Integer> entry : map2.entrySet()) {
            Holder<Enchantment> key = entry.getKey();
            Integer value = entry.getValue();


            if (result.containsKey(key)) {
                Integer existingValue = result.get(key);
                int maxLevel = key.value().definition().maxLevel();

                if (existingValue.equals(value) && existingValue < maxLevel) {

                    result.put(key, existingValue + 1);
                } else {

                    result.put(key, Math.min(Math.max(existingValue, value), maxLevel));
                }
            } else {
                result.put(key, Math.min(value, key.value().definition().maxLevel()));
            }
        }

        return result;
    }

    private boolean progresssFinished() {
        return progress >= maxProgress;
    }

    private void increaseCraftingProgress() {
        progress++;
    }


    private boolean hasRecipe() {

        boolean hasCraftingItem = !this.itemHandler.getStackInSlot(LEFT_INPUT_SLOT).isEmpty()
                && !this.itemHandler.getStackInSlot(RIGHT_INPUT_SLOT).isEmpty()
                && this.itemHandler.getStackInSlot(COST_SLOT).is(Items.EMERALD);

        ItemStack result = this.itemHandler.getStackInSlot(LEFT_INPUT_SLOT);

        return hasCraftingItem && canInsertAmountIntoOutputSlot(result.getCount()) && canInsertItemIntoOutputSlot(result.getItem());
    }

    private boolean canInsertItemIntoOutputSlot(Item item) {
        return this.itemHandler.getStackInSlot(OUTPUT_SLOT).isEmpty() || this.itemHandler.getStackInSlot(OUTPUT_SLOT).is(item);
    }

    private boolean canInsertAmountIntoOutputSlot(int count) {
        return this.itemHandler.getStackInSlot(OUTPUT_SLOT).getCount() + count <= this.itemHandler.getStackInSlot(OUTPUT_SLOT).getMaxStackSize();
    }
}
