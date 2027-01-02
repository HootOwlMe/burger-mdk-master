package net.hootowlme.burgermod.enchantment;

import net.hootowlme.burgermod.BurgerMod;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;

// In 1.21.1 enchantments are data-driven records loaded from datapacks, not
// registered through DeferredRegister: RegisterEvent is only fired for
// BuiltInRegistries entries, so a DeferredRegister<Enchantment> would silently
// never register. These enchantments are generated as JSON by
// ModEnchantmentProvider and referenced here by ResourceKey only.
// Air Walker has no passive effects (handled by the player tick in BurgerMod);
// Lightning Striker is handled by AttackEntityEvent in ModEvents.
public class ModEnchantments {

    public static final ResourceKey<Enchantment> LIGHTNING_STRIKER =
            ResourceKey.create(Registries.ENCHANTMENT, ResourceLocation.fromNamespaceAndPath(BurgerMod.MOD_ID, "lightning_striker"));

    public static final ResourceKey<Enchantment> AIR_WALKER =
            ResourceKey.create(Registries.ENCHANTMENT, ResourceLocation.fromNamespaceAndPath(BurgerMod.MOD_ID, "air_walker"));

    public static Enchantment createLightningStriker(HolderSet<Item> supportedItems) {
        return new Enchantment(
                Component.translatable("enchantment.burgermod.lightning_striker"),
                Enchantment.definition(
                        supportedItems,
                        10, 2,
                        Enchantment.dynamicCost(2, 2),
                        Enchantment.dynamicCost(2, 2),
                        10,
                        EquipmentSlotGroup.HEAD
                ),
                HolderSet.empty(),
                net.minecraft.core.component.DataComponentMap.builder().build()
        );
    }

    public static Enchantment createAirWalker(HolderSet<Item> supportedItems) {
        return new Enchantment(
                Component.translatable("enchantment.burgermod.air_walker"),
                Enchantment.definition(
                        supportedItems,
                        5, 2,
                        Enchantment.dynamicCost(2, 2),
                        Enchantment.dynamicCost(2, 2),
                        10,
                        EquipmentSlotGroup.FEET
                ),
                HolderSet.empty(),
                net.minecraft.core.component.DataComponentMap.builder().build()
        );
    }

    public static int size() {
        return 2;
    }

    // Resolve through the level's registry access: the enchantment registry is
    // datapack-loaded, so there is no bindable DeferredHolder for it.
    public static Holder<Enchantment> resolve(Level level, ResourceKey<Enchantment> key) {
        return level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(key);
    }

    public static int getLevel(Level level, ResourceKey<Enchantment> enchantment, LivingEntity entity) {
        return EnchantmentHelper.getEnchantmentLevel(resolve(level, enchantment), entity);
    }
}
