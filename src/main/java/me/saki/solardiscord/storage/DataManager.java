package me.saki.solardiscord.storage;

import me.saki.solardiscord.SolarDiscord;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

public class DataManager {

    private final File file;
    private final FileConfiguration config;

    public DataManager(SolarDiscord plugin) {
        this.file = new File(plugin.getDataFolder(), "vinculos.yml");
        if (!file.exists()) {
            try { file.createNewFile(); } catch (IOException e) { e.printStackTrace(); }
        }
        this.config = YamlConfiguration.loadConfiguration(file);
    }

    public void saveLink(UUID uuid, String discordId) {
        config.set("data." + discordId, uuid.toString());
        try {
            config.save(file);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public String getNickFromDiscord(String discordId) {
        String uuidStr = config.getString("data." + discordId);
        if (uuidStr == null) return null;
        return org.bukkit.Bukkit.getOfflinePlayer(UUID.fromString(uuidStr)).getName();
    }
}
