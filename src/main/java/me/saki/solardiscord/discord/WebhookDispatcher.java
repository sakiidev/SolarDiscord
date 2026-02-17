package me.saki.solardiscord.discord;

import com.google.gson.JsonObject;
import me.saki.solardiscord.SolarDiscord;
import org.bukkit.Bukkit;

import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public class WebhookDispatcher {

    public static void send(String nick, String content) {
        String urlString = SolarDiscord.getInstance().getConfig().getString("logs.webhook-url");
        if (urlString == null || urlString.isEmpty()) return;

        Bukkit.getScheduler().runTaskAsynchronously(SolarDiscord.getInstance(), () -> {
            try {
                URL url = new URL(urlString);
                HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                connection.setRequestMethod("POST");
                connection.setRequestProperty("Content-Type", "application/json");
                connection.setDoOutput(true);

                JsonObject json = new JsonObject();
                json.addProperty("username", nick);
                json.addProperty("avatar_url", "https://mc-heads.net/avatar/" + nick);
                json.addProperty("content", content);

                try (OutputStream os = connection.getOutputStream()) {
                    os.write(json.toString().getBytes(StandardCharsets.UTF_8));
                }
                connection.getResponseCode();
            } catch (Exception e) {
                SolarDiscord.getInstance().getLogger().warning("Falha ao despachar Webhook: " + e.getMessage());
            }
        });
    }
}
