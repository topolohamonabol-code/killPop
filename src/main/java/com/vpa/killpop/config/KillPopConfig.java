package com.vpa.killpop.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class KillPopConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("killpop.json");
    private static KillPopConfig INSTANCE = new KillPopConfig();
    public boolean playerKills = true, mobKills = true, soundEnabled = true, effectEnabled = true;
    public double scale = 1.0, speed = 1.0;
    public int durationTicks = 35, offsetX = 0, offsetY = 0;
    public String animation = "ZOOM_POP", imagePath = "", soundPath = "";
    public static KillPopConfig get() { return INSTANCE; }
    public static void load() {
        try { if (Files.exists(FILE)) { KillPopConfig loaded = GSON.fromJson(Files.readString(FILE), KillPopConfig.class); if (loaded != null) INSTANCE = loaded; } else save(); }
        catch (Exception e) { System.err.println("[KillPop] Could not load config: " + e.getMessage()); }
    }
    public static void save() {
        try { Files.createDirectories(FILE.getParent()); Files.writeString(FILE, GSON.toJson(INSTANCE)); }
        catch (IOException e) { System.err.println("[KillPop] Could not save config: " + e.getMessage()); }
    }
}
