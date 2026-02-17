package me.saki.solardiscord.discord;

import me.saki.solardiscord.SolarDiscord;
import net.dv8tion.jda.api.EmbedBuilder;
import net.dv8tion.jda.api.entities.MessageEmbed;
import net.luckperms.api.LuckPermsProvider;
import net.luckperms.api.model.group.Group;
import net.luckperms.api.model.user.User;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.Statistic;

import java.awt.Color;

public class EmbedFactory {

    public static MessageEmbed buildStats(String nick) {
        final OfflinePlayer player = Bukkit.getOfflinePlayer(nick);
        final EmbedBuilder embed = new EmbedBuilder();

        // Integração com LuckPerms para obtenção de cargos e cores
        final User lpUser = LuckPermsProvider.get().getUserManager().getUser(player.getUniqueId());
        final String groupName = (lpUser != null) ? lpUser.getPrimaryGroup() : "default";
        final Group group = LuckPermsProvider.get().getGroupManager().getGroup(groupName);
        
        final String displayName = (group != null && group.getDisplayName() != null) ? group.getDisplayName() : groupName;
        final String formattedRank = displayName.substring(0, 1).toUpperCase() + displayName.substring(1).toLowerCase();

        // Configuração estética da Embed
        embed.setTitle("Estatísticas • " + nick);
        embed.setColor(Color.decode(SolarDiscord.getInstance().getConfig().getString("cargos-cores." + groupName.toLowerCase(), "#FFFFFF")));
        embed.setThumbnail("https://starlightskins.lunareclipse.studio/render/dungeons/" + nick + "/bust?borderHighlight=true&borderHighlightRadius=5");

        // Tratamento de compatibilidade da estatística de tempo de jogo
        Statistic playTimeStat;
        try {
            playTimeStat = Statistic.valueOf("PLAY_ONE_MINUTE");
        } catch (IllegalArgumentException e) {
            playTimeStat = Statistic.valueOf("PLAYTIME");
        }

        embed.setDescription(String.format(
            "**Rank:** %s\n" +
            "**Clan:** %s\n" +
            "**Money:** %s\n" +
            "**Abates:** %d\n" +
            "**Mortes:** %d\n" +
            "**Tempo de jogo:** %s",
            formattedRank,
            "Nenhum", 
            "0.00",   
            player.getStatistic(Statistic.PLAYER_KILLS),
            player.getStatistic(Statistic.DEATHS),
            formatTime(player.getStatistic(playTimeStat))
        ));

        embed.setFooter("Desenvolvido por saki");
        return embed.build();
    }

    private static String formatTime(int ticks) {
        long seconds = ticks / 20;
        long hours = seconds / 3600;
        long minutes = (seconds % 3600) / 60;
        return String.format("%dh %dm", hours, minutes);
    }
}
