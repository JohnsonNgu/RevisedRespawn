package com.witherziby.revisedrespawn.sound;

import com.witherziby.revisedrespawn.RevisedRespawn;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.common.util.ForgeSoundType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUND_EVENT =
            DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, RevisedRespawn.MODID);

    public static final RegistryObject<SoundEvent> CHALICE_USE = registerSoundEvents("block_chalice_use");

    public static final RegistryObject<SoundEvent> CHALICE_PLACE = registerSoundEvents("block_chalice_place");
    public static final RegistryObject<SoundEvent> CHALICE_BREAK = registerSoundEvents("block_chalice_break");
    public static final RegistryObject<SoundEvent> CHALICE_STEP = registerSoundEvents("block_chalice_step");
    public static final RegistryObject<SoundEvent> CHALICE_HIT = registerSoundEvents("block_chalice_hit");
    public static final RegistryObject<SoundEvent> CHALICE_FALL = registerSoundEvents("block_chalice_fall");

    public static final ForgeSoundType CHALICE_BLOCK_SOUNDS = new ForgeSoundType(1f, 1f,
            ModSounds.CHALICE_BREAK, ModSounds.CHALICE_STEP, ModSounds.CHALICE_PLACE, ModSounds.CHALICE_HIT ,ModSounds.CHALICE_FALL);

    private static RegistryObject<SoundEvent> registerSoundEvents(String name) {
        return SOUND_EVENT.register(name, () -> SoundEvent.createVariableRangeEvent(new ResourceLocation(RevisedRespawn.MODID, name)));
    }

    public static void register(IEventBus eventBus) {
        SOUND_EVENT.register(eventBus);
    }
}
