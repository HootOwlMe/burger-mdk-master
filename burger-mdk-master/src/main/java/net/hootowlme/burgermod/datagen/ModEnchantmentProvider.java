package net.hootowlme.burgermod.datagen;

import net.hootowlme.burgermod.BurgerMod;
import net.hootowlme.burgermod.enchantment.ModEnchantments;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;

import java.util.concurrent.CompletableFuture;

// Generates data/burgermod/enchantment/*.json. In 1.21.1 enchantments are
// datapack-loaded, so they must be generated as JSON (a DeferredRegister<
// Enchantment> would never fire RegisterEvent and silently register nothing).
public class ModEnchantmentProvider implements DataProvider {

    private final PackOutput.PathProvider pathProvider;
    private final CompletableFuture<HolderLookup.Provider> lookupProvider;

    public ModEnchantmentProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        this.pathProvider = output.createRegistryElementsPathProvider(Registries.ENCHANTMENT);
        this.lookupProvider = lookupProvider;
    }

    @Override
    public CompletableFuture<?> run(CachedOutput output) {
        return lookupProvider.thenCompose(registries -> {
            HolderSet<Item> headArmor = registries.lookupOrThrow(Registries.ITEM).getOrThrow(ItemTags.HEAD_ARMOR);
            HolderSet<Item> footArmor = registries.lookupOrThrow(Registries.ITEM).getOrThrow(ItemTags.FOOT_ARMOR);

            return CompletableFuture.allOf(
                    save(output, registries, ModEnchantments.LIGHTNING_STRIKER, ModEnchantments.createLightningStriker(headArmor)),
                    save(output, registries, ModEnchantments.AIR_WALKER, ModEnchantments.createAirWalker(footArmor))
            );
        });
    }

    private CompletableFuture<?> save(CachedOutput output, HolderLookup.Provider registries,
                                      ResourceKey<Enchantment> key, Enchantment enchantment) {
        return DataProvider.saveStable(output, registries, Enchantment.DIRECT_CODEC, enchantment, pathProvider.json(key.location()));
    }

    @Override
    public String getName() {
        return BurgerMod.MOD_ID + " enchantments";
    }
}
