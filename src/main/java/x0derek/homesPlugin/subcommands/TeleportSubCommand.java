package x0derek.homesPlugin.subcommands;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import x0derek.homesPlugin.HomesPlugin;
import x0derek.homesPlugin.SubCommand;

public class TeleportSubCommand implements SubCommand {
    private FileConfiguration config;
    private HomesPlugin plugin;

    public TeleportSubCommand(FileConfiguration config, HomesPlugin plugin) {
        this.config = config;
        this.plugin = plugin;
    }

    @Override
    public void execute(Player player, String[] args) {
        if (args.length == 0){
            player.sendMessage(ChatColor.RED + "Usage: /home tp <home>");
            return;
        }
        if (config.get("homes." + player.getName() + "." + args[0]) == null) {
            player.sendMessage(ChatColor.RED + "Home " + args[0] + " not found!");
            return;
        }
        double x = config.getDouble("homes." + player.getName() + "." + args[0] + ".x");
        double y = config.getDouble("homes." + player.getName() + "." + args[0] + ".y");
        double z = config.getDouble("homes." + player.getName() + "." + args[0] + ".z");
        String worldName = config.getString("homes." + player.getName() + "." + args[0] + ".world");
        World world = Bukkit.getWorld(worldName);
        Location location = new Location(world, x, y, z);
        player.teleport(location);
        player.sendMessage(ChatColor.GREEN + "Teleported to home " + args[0]);
        return;
    }
}
