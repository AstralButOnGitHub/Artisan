package dev.astral.artisan.client;

import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.fabricmc.loader.api.FabricLoader;

import java.nio.file.Files;
import java.nio.file.Path;

public class ArtisanConfig {
    private static final Path CONFIG_PATH = FabricLoader.getInstance().getConfigDir().resolve("easels.json");

    public static boolean colorPickerEnabled = false;

    public static void load() {
        if (!Files.exists(CONFIG_PATH)) {
            save();
            return;
        }
        try {
            String json = Files.readString(CONFIG_PATH);
            JsonObject obj = JsonParser.parseString(json).getAsJsonObject();
            colorPickerEnabled = obj.get("colorPickerEnabled").getAsBoolean();
        } catch (Exception e) {
            System.err.println("Failed to load Easels config: " + e.getMessage());
        }
    }

    public static void save() {
        try {
            JsonObject obj = new JsonObject();
            obj.addProperty("colorPickerEnabled", colorPickerEnabled);
            Files.writeString(CONFIG_PATH, new GsonBuilder().setPrettyPrinting().create().toJson(obj));
        } catch (Exception e) {
            System.err.println("Failed to save Easels config: " + e.getMessage());
        }
    }
}