package me.saki.solardiscord.commands;

import me.saki.solardiscord.SolarDiscord;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.Random;

public class VincularCommand implements CommandExecutor {

    private final SolarDiscord plugin;

    public VincularCommand(SolarDiscord plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("Comando apenas para jogadores.");
            return true;
        }

        Player player = (Player) sender;
        String code = generateCode();
        
        plugin.getPendingLinks().put(code, player.getUniqueId());

        player.sendMessage("§6§lSOLAR NETWORK");
        player.sendMessage("§eSeu código de vínculo é: §b" + code);
        player.sendMessage("§fEnvie este código na DM do nosso bot no Discord.");
        
        return true;
    }

    private String generateCode() {
        return String.format("%06d", new Random().nextInt(999999));
    }
}
