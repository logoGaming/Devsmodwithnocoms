package io.github.logogaming.brine.sound;

import io.github.logogaming.brine.Brine;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvent;

public class BrineSoundEvents {
    public static final SoundEvent POOPING = register("poo");
    public static final SoundEvent FLY = register("fly");

    private static SoundEvent register(String name) {
        return Registry.register(
                BuiltInRegistries.SOUND_EVENT,
                name,
                SoundEvent.createVariableRangeEvent(Brine.id(name))
        );
    }

    public static void init() {}
}
