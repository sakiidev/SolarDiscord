package me.saki.solardiscord.listeners;

import me.saki.solardiscord.discord.WebhookDispatcher;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;

/**
 * Classe responsável por capturar as comunicações no chat do Minecraft
 * e replicá-las no Discord através de Webhooks.
 */
public class MinecraftChatListener implements Listener {

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onPlayerChat(AsyncPlayerChatEvent event) {
        final String playerName = event.getPlayer().getName();
        final String messageContent = event.getMessage();
        
        // Despacho da mensagem para o integrador de Webhook
        WebhookDispatcher.send(playerName, messageContent);
    }
}
