package x0derek.homesPlugin.subcommands;

import org.bukkit.ChatColor;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import x0derek.homesPlugin.HomesPlugin;
import x0derek.homesPlugin.SubCommand;

public class DeleteSubCommand implements SubCommand {
    private FileConfiguration config;
    private HomesPlugin plugin;

    public DeleteSubCommand(FileConfiguration config, HomesPlugin plugin) {
        this.config = config;
        this.plugin = plugin;
    }
    @Override
    public void execute(Player player, String[] args) {
        if (args.length == 0){
            player.sendMessage(ChatColor.RED + "Usage: /home delete <home>");
            return;
        }
        if (config.get("homes." + player.getName() + "." + args[0]) == null) {
            player.sendMessage(ChatColor.RED + "Home " + args[0] + " not found!");
            return;
        }
        config.set("homes." + player.getName() + "." + args[0], null);
        plugin.saveConfig();
        player.sendMessage(ChatColor.GREEN + "Deleted Home " + args[0]);
        return;
    }
}
