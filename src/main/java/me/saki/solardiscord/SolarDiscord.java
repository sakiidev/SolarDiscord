package me.saki.solardiscord;

import me.saki.solardiscord.commands.VincularCommand;
import me.saki.solardiscord.discord.BotManager;
import me.saki.solardiscord.listeners.MinecraftChatListener;
import me.saki.solardiscord.storage.DataManager;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class SolarDiscord extends JavaPlugin {

    private static SolarDiscord instance;
    private BotManager botManager;
    private DataManager dataManager;
    private final Map<String, UUID> pendingLinks = new HashMap<>();

    @Override
    public void onEnable() {
        instance = this;
        
        // Inicialização das configurações padrões
        this.saveDefaultConfig();

        // Inicialização dos gerenciadores de dados e bot
        this.dataManager = new DataManager(this);
        this.botManager = new BotManager(this);

        // Inicialização do bot do Discord em ambiente assíncrono para preservar a performance do servidor
        this.getServer().getScheduler().runTaskAsynchronously(this, () -> this.botManager.initialize());

        // Registro de comandos e ouvintes de eventos
        this.getCommand("vincular").setExecutor(new VincularCommand(this));
        this.getServer().getPluginManager().registerEvents(new MinecraftChatListener(), this);

        this.getLogger().info("Plugin SolarDiscord inicializado com êxito. Autor: saki.");
    }

    @Override
    public void onDisable() {
        if (this.botManager != null) {
            this.botManager.shutdown();
        }
    }

    public static SolarDiscord getInstance() {
        return instance;
    }

    public BotManager getBotManager() {
        return botManager;
    }

    public DataManager getDataManager() {
        return dataManager;
    }

    public Map<String, UUID> getPendingLinks() {
        return pendingLinks;
    }
}
