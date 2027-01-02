package net.hootowlme.burgermod.item.custom;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

import org.jetbrains.annotations.Nullable;
import java.util.List;

public class FuelItem extends Item {

    public FuelItem(Properties pProperties){
        super(pProperties);
    }

    @Override
    public void appendHoverText(ItemStack pStack, @org.jetbrains.annotations.Nullable Item.TooltipContext pContext, List<Component> pTooltipComponents, TooltipFlag pIsAdvanced) {
        pTooltipComponents.add(Component.literal(" (burnable)").withStyle(ChatFormatting.getById(3)));
        super.appendHoverText(pStack, pContext, pTooltipComponents, pIsAdvanced);
    }

}
