package me.saki.solardiscord.discord;

import me.saki.solardiscord.SolarDiscord;
import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.JDABuilder;
import net.dv8tion.jda.api.entities.Activity;
import net.dv8tion.jda.api.interactions.commands.OptionType;
import net.dv8tion.jda.api.interactions.commands.build.Commands;
import net.dv8tion.jda.api.requests.GatewayIntent;
import net.dv8tion.jda.api.utils.MemberCachePolicy;
import net.dv8tion.jda.api.utils.cache.CacheFlag;

/**
 * Gerenciador central da instância do bot Discord.
 * Responsável pela configuração, conexão e registro de funcionalidades da API JDA.
 */
public class BotManager {

    private final SolarDiscord plugin;
    private JDA jdaInstance;

    public BotManager(SolarDiscord plugin) {
        this.plugin = plugin;
    }

    /**
     * Inicializa a conexão com os servidores do Discord.
     */
    public void initialize() {
        final String token = this.plugin.getConfig().getString("bot-token");

        if (token == null || token.isEmpty() || token.equals("TOKEN_AQUI")) {
            this.plugin.getLogger().severe("[Discord] Falha na inicialização: Token não configurado no arquivo config.yml.");
            return;
        }

        try {
            // No JDA 5.x, o build() lança InterruptedException, mas não mais LoginException diretamente.
            this.jdaInstance = JDABuilder.createDefault(token)
                    .setEnabledIntents(
                            GatewayIntent.DIRECT_MESSAGES,
                            GatewayIntent.GUILD_MESSAGES,
                            GatewayIntent.MESSAGE_CONTENT
                    )
                    .disableCache(
                            CacheFlag.VOICE_STATE,
                            CacheFlag.EMOJI,
                            CacheFlag.STICKER,
                            CacheFlag.SCHEDULED_EVENTS
                    )
                    .setMemberCachePolicy(MemberCachePolicy.NONE)
                    .setActivity(Activity.playing("Solar Network"))
                    .addEventListeners(new DiscordListeners(this.plugin))
                    .build()
                    .awaitReady();

            this.registerSlashCommands();
            this.plugin.getLogger().info("[Discord] Bot conectado e comandos de barra registrados com sucesso.");

        } catch (InterruptedException exception) {
            this.plugin.getLogger().severe("[Discord] A thread de conexão foi interrompida: " + exception.getMessage());
            Thread.currentThread().interrupt();
        } catch (Exception exception) {
            this.plugin.getLogger().severe("[Discord] Ocorreu um erro inesperado ao iniciar o bot: " + exception.getMessage());
            exception.printStackTrace();
        }
    }

    /**
     * Registra os comandos globais do bot.
     */
    private void registerSlashCommands() {
        if (this.jdaInstance == null) return;

        this.jdaInstance.updateCommands().addCommands(
                Commands.slash("stats", "Exibe as estatísticas de um jogador.")
                        .addOption(OptionType.STRING, "nick", "Nick do jogador para consulta.", false),
                Commands.slash("vincular", "Instruções para vincular sua conta do Minecraft.")
        ).queue();
    }

    /**
     * Encerra a conexão com o Discord.
     */
    public void shutdown() {
        if (this.jdaInstance != null) {
            this.jdaInstance.shutdown();
            this.plugin.getLogger().info("[Discord] Conexão com a API do Discord encerrada.");
        }
    }

    public JDA getJdaInstance() {
        return this.jdaInstance;
    }
}
