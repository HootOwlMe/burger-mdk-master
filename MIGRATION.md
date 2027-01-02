# Migration: Forge 1.20.1 → NeoForge 1.21.1

Ported with NeoForge `21.1.251` / Java 21. Verified with `./gradlew build`,
`./gradlew runData`, and a headless `./gradlew runServer` (clean start, no
errors). The built jar is `build/libs/burgermod-0.1-1.21.1.jar`.

## Build system
- `net.minecraftforge.gradle` → `net.neoforged.moddev` 2.0.148.
- `META-INF/mods.toml` → `META-INF/neoforge.mods.toml` (values hardcoded,
  `version="0.1-1.21.1"`, neoforge `[21.1,)`, minecraft `[1.21.1]`).
- Gradle wrapper bumped to 8.8; Parchment mappings dropped (official mappings).
- `src/generated/resources` is wired into the main resources so datagen output
  ships in the jar. Run `./gradlew runData` after changing datagen providers.
- JEI: `compileOnly mezz.jei:jei-1.21.1-neoforge-api:19.21.0.247`.

## API changes that matter
- **Registry holders**: `RegistryObject` → `DeferredHolder`. `DeferredRegister`
  still used, but `BuiltInRegistries` / `Registries` replace `ForgeRegistries`.
- **Enchantments are data-driven records** in 1.21.1. The old
  `AirWalkerEnchantment` / `LightningStrikerEnchantment` subclasses were
  deleted; `ModEnchantments` builds `Enchantment.definition(...)` records
  and `ModEnchantmentProvider` datagens them as
  `data/burgermod/enchantment/*.json`. Do **not** use
  `DeferredRegister<Enchantment>`: `RegisterEvent` is only fired for
  `BuiltInRegistries` entries, so enchantment entries would silently never
  register (symptom: `Missing element ... burgermod:air_walker` on first
  player tick). Effects are implemented via game events instead:
  - Air Walker → `BurgerMod` player-tick handler (server-authoritative; the
    pre-port ghost-block bug fix is preserved).
  - Lightning Striker → `AttackEntityEvent` handler in `ModEvents`.
- **Blocks**: `GlassBlock` was removed — `AirWalkBlock` now extends `Block`
  with `BlockBehaviour.Properties`. Lifecycle methods (`onPlace`, `tick`,
  `useWithoutItem`, `getShape`, `getRenderShape`) live on `BlockBehaviour`;
  custom blocks must override `codec()` / use `simpleCodec`.
- **Tools**: `PickaxeItem`/`ShovelItem`/`AxeItem`/`HoeItem` constructors take
  `(Tier, Properties)` only; the incorrect-blocks tag comes from
  `SimpleTier`. `ForgeTier` → `SimpleTier`.
- **Armor materials**: registered via `DeferredRegister<ArmorMaterial>` with
  `ArmorMaterial` record-style definition.
- **Sounds**: `ForgeSoundType` → `DeferredSoundType` (suppliers);
  `SoundEvent.createVariableRangeEvent`.
- **Capabilities**: `net.neoforged.neoforge.capabilities.*`;
  `RegisterCapabilitiesEvent` is a **mod-bus** event, wired explicitly in the
  mod constructor. `FuelItem` burn-time logic was removed — grease fuel is now
  a `FurnaceFuelBurnTimeEvent` handler (800 ticks).
- **Attributes**: vanilla `Attributes.GRAVITY` and
  `BLOCK_INTERACTION_RANGE` replace `ForgeMod` placeholders.
  `AttributeModifier.Operation.ADDITION` → `ADD_VALUE`, and modifier IDs must
  be lowercase (`burger_gravity_down`, not `burgerGravityDown`).
- **Menus**: `IForgeMenuType` → `IMenuTypeExtension.create(...)`;
  `MenuScreens.register` moved to `RegisterMenuScreensEvent`.
- **Entities**: `Mob.createMobAttributes()`; `defineSynchedData` takes a
  `SynchedEntityData.Builder`; `EntityModel.renderToBuffer` removed (provided
  by `HierarchicalModel`). `MeleeAttackGoal` API reduced — custom attack
  animation logic now hooks `checkAndPerformAttack(LivingEntity)`.
- **Events**: `BuildCreativeModeTabContentsEvent` is a mod-bus event (removed
  stray `@SubscribeEvent` in `BurgerMod` — it is registered via
  `modEventBus.addListener`). `RegisterSpawnPlacementsEvent` added for both
  mobs.
- **Loot modifiers**: `Codec`/`Supplier` → `MapCodec` with
  `BuiltInRegistries.*.byNameCodec()` and `LootTableIdCondition.builder(...)`.
- **Data formats** (1.21.1): recipes in `data/<ns>/recipe/`, loot tables in
  `data/<ns>/loot_table/`, advancements in `data/<ns>/advancement/`,
  biome modifiers in `data/<ns>/neoforge/biome_modifier/`. Recipe results use
  `"id"` (not `"item"`); loot condition `random_chance_with_looting` →
  `random_chance`. `pack.mcmeta` format is 46.
- **Datapack-loaded registries**: `minecraft:enchantment` (and `jukebox_song`,
  `creative_mode_tab`) are not `BuiltInRegistries` entries, so
  `DeferredHolder.get()`/`value()` can never bind and throws
  `IllegalStateException: Registry not present`. Enchantments and jukebox
  songs must be generated as datagen JSON (`ModEnchantmentProvider`,
  `ModJukeboxSongProvider`) and referenced by `ResourceKey` only; resolve
  holders through
  `level.registryAccess().lookupOrThrow(...).getOrThrow(key)`
  (see `ModEnchantments.getLevel`). `getKey()`/`getId()` are always safe.
- **Misc**: `NetworkHooks.openScreen` → `ServerPlayer.openMenu(...)`;
  `ForgeHooks.canCropGrow` → `CommonHooks.canCropGrow`;
  `ItemStack.hurtAndBreak(int, LivingEntity, EquipmentSlot)`;
  `javax.annotation.*` → JetBrains annotations; `Mod.EventBusSubscriber.Bus`
  → `EventBusSubscriber.Bus` (deprecated but functional).

## Needs in-game testing (not verified headless)
- Air Walker trail rendering/expiry (the earlier ghost-block fix).
- Advanced Anvil UI + enchantment/trim application.
- Entity models/renderers, spawn eggs, jukebox disc, JEI integration.
- Villager trades and the burger master profession.
