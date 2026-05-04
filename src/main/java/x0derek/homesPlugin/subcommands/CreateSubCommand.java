package x0derek.homesPlugin.subcommands;
import org.bukkit.ChatColor;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import x0derek.homesPlugin.HomesPlugin;
import x0derek.homesPlugin.SubCommand;

public class CreateSubCommand implements SubCommand {
    private FileConfiguration config;
    private HomesPlugin plugin;

    public CreateSubCommand(FileConfiguration config, HomesPlugin plugin) {
        this.config = config;
        this.plugin = plugin;
    }

    @Override
    public void execute(Player player, String[] args) {
        if (args.length == 0){
            player.sendMessage(ChatColor.RED + "Usage: /home create <home>");
            return;
        }
        if (config.get("homes." + player.getName() + "." + args[0]) != null) {
            player.sendMessage(ChatColor.RED + "Home " + args[0] + " already exists!");
            return;
        }
        config.set("homes." + player.getName() + "." + args[0] + ".x", player.getLocation().getX());
        config.set("homes." + player.getName() + "." + args[0] + ".y", player.getLocation().getY());
        config.set("homes." + player.getName() + "." + args[0] + ".z", player.getLocation().getZ());
        config.set("homes." + player.getName() + "." + args[0] + ".world", player.getWorld().getName());
        plugin.saveConfig();
        player.sendMessage(ChatColor.GREEN + "Created Home " + args[0]);
        return;
    }
}
