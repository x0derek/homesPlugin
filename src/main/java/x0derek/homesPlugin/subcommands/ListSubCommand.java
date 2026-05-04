package x0derek.homesPlugin.subcommands;

import net.md_5.bungee.api.ChatColor;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import x0derek.homesPlugin.HomesPlugin;
import x0derek.homesPlugin.SubCommand;

import java.util.concurrent.atomic.AtomicInteger;

public class ListSubCommand implements SubCommand {
    private FileConfiguration config;
    private HomesPlugin plugin;

    public ListSubCommand(FileConfiguration config, HomesPlugin plugin) {
        this.config = config;
        this.plugin = plugin;
    }
    @Override
    public void execute(Player player, String[] args) {
        player.sendMessage(ChatColor.GOLD + "" + ChatColor.BOLD + "=== Home List ===");
        AtomicInteger i = new AtomicInteger(1);
        config.getConfigurationSection("homes." + player.getName())
                .getKeys(false)
                .forEach(home -> {
                    player.sendMessage(ChatColor.YELLOW + "" + i.getAndIncrement() + ChatColor.GREEN + ". " + home);
        });
        player.sendMessage(ChatColor.GOLD + "" + ChatColor.BOLD + "===========================");
    }
}
