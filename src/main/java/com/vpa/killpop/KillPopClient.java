package com.vpa.killpop;

import com.vpa.killpop.config.KillPopConfig;
import com.vpa.killpop.hud.KillPopHud;
import com.vpa.killpop.screen.KillPopScreen;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;
import net.minecraft.sound.SoundEvents;

public final class KillPopClient implements ClientModInitializer {
    public static final String MOD_ID = "killpop";
    private static KeyBinding openSettingsKey;
    @Override public void onInitializeClient() {
        KillPopConfig.load(); KillPopSounds.register(); HudRenderCallback.EVENT.register(KillPopHud::render);
        openSettingsKey = KeyBindingHelper.registerKeyBinding(new KeyBinding("key.killpop.open_settings", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_K, KeyBinding.Category.MISC));
        ClientTickEvents.END_CLIENT_TICK.register(client -> { while (openSettingsKey.wasPressed()) if (client.currentScreen == null) client.setScreen(new KillPopScreen()); });
    }
    public static void triggerKillEffect(boolean playerKill) {
        var client = net.minecraft.client.MinecraftClient.getInstance(); if (client.player == null || client.world == null) return;
        KillPopConfig cfg = KillPopConfig.get(); if (playerKill && !cfg.playerKills) return; if (!playerKill && !cfg.mobKills) return;
        if (cfg.effectEnabled) KillPopHud.show(playerKill);
        if (cfg.soundEnabled) { var sound = cfg.soundPath != null && !cfg.soundPath.isBlank() ? KillPopSounds.CUSTOM_KILL : SoundEvents.ENTITY_EXPERIENCE_ORB_PICKUP;
            client.world.playSound(client.player, client.player.getX(), client.player.getY(), client.player.getZ(), sound, net.minecraft.sound.SoundCategory.PLAYERS, 0.9f, 1.0f); }
    }
}
