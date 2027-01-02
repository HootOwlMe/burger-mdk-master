package net.hootowlme.burgermod.datagen;

import net.hootowlme.burgermod.BurgerMod;
import net.hootowlme.burgermod.item.ModItems;
import net.hootowlme.burgermod.sound.ModSounds;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.item.JukeboxSong;

import java.util.concurrent.CompletableFuture;

// Generates data/burgermod/jukebox_song/*.json. Like enchantments, jukebox
// songs are datapack-loaded, so they must be generated as JSON rather than
// registered through a DeferredRegister (RegisterEvent never fires for
// datapack-loaded registries).
public class ModJukeboxSongProvider implements DataProvider {

    private final PackOutput.PathProvider pathProvider;
    private final CompletableFuture<HolderLookup.Provider> lookupProvider;

    public ModJukeboxSongProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        this.pathProvider = output.createRegistryElementsPathProvider(Registries.JUKEBOX_SONG);
        this.lookupProvider = lookupProvider;
    }

    @Override
    public CompletableFuture<?> run(CachedOutput output) {
        return lookupProvider.thenCompose(registries -> {
            Holder<SoundEvent> sound = registries.lookupOrThrow(Registries.SOUND_EVENT).getOrThrow(ModSounds.SCHEMING_WEASEL.getKey());
            JukeboxSong song = new JukeboxSong(sound, Component.translatable("item.burgermod.scheming_weasel_disc"), 1780f / 20f, 6);
            return DataProvider.saveStable(output, registries, JukeboxSong.DIRECT_CODEC, song, pathProvider.json(ModItems.SCHEMING_WEASEL_SONG.location()));
        });
    }

    @Override
    public String getName() {
        return BurgerMod.MOD_ID + " jukebox songs";
    }
}
