package net.hootowlme.burgermod.item;

import net.hootowlme.burgermod.util.ModTags;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.SimpleTier;

public class ModToolTiers {

    public static final Tier BURGER = new SimpleTier(ModTags.Blocks.NEEDS_BURGER_TOOL, 6969, 5f, 4f, 100, () -> Ingredient.of(ModItems.BURGER.get()));

}
