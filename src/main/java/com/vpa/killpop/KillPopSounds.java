package com.vpa.killpop;

import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;

public final class KillPopSounds {
    public static final Identifier AMONG_US_KILL_ID = Identifier.of("killpop", "among_us_kill");
    public static final SoundEvent AMONG_US_KILL = SoundEvent.of(AMONG_US_KILL_ID);
    public static final Identifier CUSTOM_KILL_ID = Identifier.of("killpop", "custom_kill");
    public static final SoundEvent CUSTOM_KILL = SoundEvent.of(CUSTOM_KILL_ID);
    private KillPopSounds() {}
    public static void register() { Registry.register(Registries.SOUND_EVENT, AMONG_US_KILL_ID, AMONG_US_KILL); Registry.register(Registries.SOUND_EVENT, CUSTOM_KILL_ID, CUSTOM_KILL); }
}
