package net.hootowlme.burgermod.sound;

import net.hootowlme.burgermod.BurgerMod;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.level.block.SoundType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.util.DeferredSoundType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS =
            DeferredRegister.create(BuiltInRegistries.SOUND_EVENT, BurgerMod.MOD_ID);



    public static final DeferredHolder<SoundEvent, SoundEvent> BURGER_DETECTOR_FOUND = registerSoundEvents("burger_detector_found");

    public static final DeferredHolder<SoundEvent, SoundEvent> BURGER_BLOCK_BREAK = registerSoundEvents("burger_block_break");
    public static final DeferredHolder<SoundEvent, SoundEvent> BURGER_BLOCK_STEP = registerSoundEvents("burger_block_step");
    public static final DeferredHolder<SoundEvent, SoundEvent> BURGER_BLOCK_FALL = registerSoundEvents("burger_block_fall");
    public static final DeferredHolder<SoundEvent, SoundEvent> BURGER_SOUND_PLACE = registerSoundEvents("burger_block_place");
    public static final DeferredHolder<SoundEvent, SoundEvent> BURGER_BLOCK_HIT = registerSoundEvents("burger_block_hit");


    public static final DeferredHolder<SoundEvent, SoundEvent> WHITE_NOISE = registerSoundEvents("white_noise");

    public static final DeferredHolder<SoundEvent, SoundEvent> SCHEMING_WEASEL = registerSoundEvents("scheming_weasel_disc");


    public static final SoundType BURGER_BLOCK_SOUNDS = new DeferredSoundType(1.25f,1.25f,
            BURGER_BLOCK_BREAK::get, BURGER_BLOCK_STEP::get, BURGER_SOUND_PLACE::get, BURGER_BLOCK_HIT::get, BURGER_BLOCK_FALL::get);


    public static DeferredHolder<SoundEvent, SoundEvent> registerSoundEvents (String name){
        return SOUND_EVENTS.register(name, () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(BurgerMod.MOD_ID, name)));
    }

    public static void register(IEventBus eventBus){
        SOUND_EVENTS.register(eventBus);
    }

}
