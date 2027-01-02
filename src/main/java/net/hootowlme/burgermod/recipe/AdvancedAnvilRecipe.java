package net.hootowlme.burgermod.recipe;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.hootowlme.burgermod.BurgerMod;
import net.minecraft.core.NonNullList;
import net.minecraft.core.HolderLookup;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public class AdvancedAnvilRecipe implements Recipe<RecipeInput> {

        private final NonNullList<Ingredient> inputItems;
        private final ItemStack output;

    public AdvancedAnvilRecipe(NonNullList<Ingredient> inputItems, ItemStack output) {
        this.inputItems = inputItems;
        this.output = output;
    }

    @Override
    public boolean matches(RecipeInput input, Level level) {

        if(level.isClientSide() || !(input instanceof SimpleContainer simpleContainer)) {
            return false;
        }

        return (inputItems.get(0).test(simpleContainer.getItem(0))) && (inputItems.get(1).test(simpleContainer.getItem(1))) ;
    }

    @Override
    public ItemStack assemble(RecipeInput input, HolderLookup.Provider registryAccess) {
        return output.copy();
    }

    @Override
    public boolean canCraftInDimensions(int i, int i1) {
        return true;
    }

    @Override
    public ItemStack getResultItem(HolderLookup.Provider registryAccess) {
        return output.copy();
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return Serializer.INSTANCE;
    }

    @Override
    public RecipeType<?> getType() {
        return Type.INSTANCE;
    }

    @Override
    public NonNullList<Ingredient> getIngredients() {
        return inputItems;
    }

    public static class Type {
        public static final RecipeType<AdvancedAnvilRecipe> INSTANCE = RecipeType.simple(ResourceLocation.fromNamespaceAndPath(BurgerMod.MOD_ID, "advanced_anvil_enchanting"));
        public static final String ID = "advanced_anvil_enchanting";
    }

    public static class Serializer implements RecipeSerializer<AdvancedAnvilRecipe>{
        public static final Serializer INSTANCE = new Serializer();

        @Override
        public MapCodec<AdvancedAnvilRecipe> codec() {
            return RecordCodecBuilder.mapCodec(inst -> inst.group(
                    Ingredient.CODEC_NONEMPTY.listOf().fieldOf("ingredients").forGetter(recipe -> recipe.inputItems.stream().toList()),
                    ItemStack.CODEC.fieldOf("output").forGetter(recipe -> recipe.output)
            ).apply(inst, (ingredients, output) -> { NonNullList<Ingredient> inputs = NonNullList.create(); inputs.addAll(ingredients); return new AdvancedAnvilRecipe(inputs, output); }));
        }

        @Override
        public StreamCodec<RegistryFriendlyByteBuf, AdvancedAnvilRecipe> streamCodec() {
            return StreamCodec.of(
                    (buf, recipe) -> {
                        buf.writeInt(recipe.inputItems.size());
                        for (Ingredient ingredient : recipe.inputItems) {
                            Ingredient.CONTENTS_STREAM_CODEC.encode(buf, ingredient);
                        }
                        ItemStack.STREAM_CODEC.encode(buf, recipe.getResultItem(null));
                    },
                    buf -> {
                        NonNullList<Ingredient> inputs = NonNullList.withSize(buf.readInt(), Ingredient.EMPTY);
                        for (int i = 0; i < inputs.size(); i++) {
                            inputs.set(i, Ingredient.CONTENTS_STREAM_CODEC.decode(buf));
                        }
                        ItemStack output = ItemStack.STREAM_CODEC.decode(buf);
                        return new AdvancedAnvilRecipe(inputs, output);
                    }
            );
        }
    }

}
