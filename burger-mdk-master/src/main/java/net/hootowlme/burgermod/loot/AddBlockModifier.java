package net.hootowlme.burgermod.loot;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.common.loot.LootModifier;
import org.jetbrains.annotations.NotNull;

public class AddBlockModifier extends LootModifier {


    public static final MapCodec<AddBlockModifier> CODEC = RecordCodecBuilder.mapCodec(inst -> codecStart(inst)
            .and(BuiltInRegistries.BLOCK.byNameCodec().fieldOf("block").forGetter(m -> m.block))
            .apply(inst, AddBlockModifier::new));

    private final Block block;

    public AddBlockModifier(LootItemCondition[] conditionsIn, @NotNull Block block) {

        super(conditionsIn);
        this.block = block;
    }


    @Override
    protected @NotNull ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> generatedLoot, LootContext lootContext) {

        for(LootItemCondition condition : this.conditions){
            if (!condition.test(lootContext)){
                return generatedLoot;
            }
        }

        generatedLoot.add(new ItemStack(this.block.asItem()));
        return generatedLoot;
    }

    @Override
    public MapCodec<? extends IGlobalLootModifier> codec() {
        return CODEC;
    }
}
