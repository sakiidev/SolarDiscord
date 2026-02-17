package me.saki.solardiscord.discord;

import me.saki.solardiscord.SolarDiscord;
import net.dv8tion.jda.api.entities.User;
import net.dv8tion.jda.api.entities.channel.ChannelType;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.events.message.MessageReceivedEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Listener dedicado a interceptar e processar eventos provenientes do Discord,
 * como mensagens privadas e interações de comandos slash.
 */
public class DiscordListeners extends ListenerAdapter {

    private final SolarDiscord plugin;

    public DiscordListeners(SolarDiscord plugin) {
        this.plugin = plugin;
    }

    @Override
    public void onMessageReceived(@NotNull MessageReceivedEvent event) {
        // Ignora mensagens enviadas por outros bots para evitar loops e processamento desnecessário
        if (event.getAuthor().isBot()) return;

        // Processa apenas mensagens recebidas via Mensagem Direta (DM)
        if (event.isFromType(ChannelType.PRIVATE)) {
            final String messageContent = event.getMessage().getContentRaw().trim();

            if (plugin.getPendingLinks().containsKey(messageContent)) {
                final UUID playerUuid = plugin.getPendingLinks().get(messageContent);
                final OfflinePlayer offlinePlayer = Bukkit.getOfflinePlayer(playerUuid);
                final String discordUserId = event.getAuthor().getId();

                // Persistência dos dados de vínculo
                plugin.getDataManager().saveLink(playerUuid, discordUserId);
                
                // Limpeza do cache temporário
                plugin.getPendingLinks().remove(messageContent);

                event.getChannel().sendMessage(String.format(
                        "✅ Autenticação concluída! Sua conta do Discord foi vinculada com sucesso ao perfil Minecraft: **%s**.",
                        offlinePlayer.getName()
                )).queue();
                
                plugin.getLogger().info(String.format("[Vínculo] O jogador %s vinculou sua conta ao ID Discord %s.", 
                        offlinePlayer.getName(), discordUserId));
            }
        }
    }

    @Override
    public void onSlashCommandInteraction(@NotNull SlashCommandInteractionEvent event) {
        final String commandName = event.getName();

        if (commandName.equalsIgnoreCase("stats")) {
            handleStatsCommand(event);
        } else if (commandName.equalsIgnoreCase("vincular")) {
            event.reply("Para vincular sua conta, entre no servidor de Minecraft e digite **/vincular**. " +
                    "Após isso, envie o código gerado nesta conversa privada.")
                    .setEphemeral(true)
                    .queue();
        }
    }

    /**
     * Processa a lógica do comando /stats, lidando com usuários vinculados e buscas manuais.
     */
    private void handleStatsCommand(SlashCommandInteractionEvent event) {
        event.deferReply().queue(); // Notifica o Discord que o comando está sendo processado

        String targetNick;

        // Verifica se o usuário forneceu um nick como argumento
        if (event.getOption("nick") != null) {
            targetNick = event.getOption("nick").getAsString();
        } else {
            // Caso contrário, tenta buscar o vínculo pelo ID do Discord do autor
            targetNick = plugin.getDataManager().getNickFromDiscord(event.getUser().getId());
        }

        if (targetNick == null) {
            event.getHook().sendMessage("❌ Não foi possível encontrar estatísticas. Forneça um nick válido ou vincule sua conta.")
                    .setEphemeral(true)
                    .queue();
            return;
        }

        // Envia a Embed construída pela EmbedFactory
        event.getHook().sendMessageEmbeds(EmbedFactory.buildStats(targetNick)).queue();
    }
}
