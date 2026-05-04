package x0derek.homesPlugin;

import net.md_5.bungee.api.ChatColor;
import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x0derek.homesPlugin.subcommands.CreateSubCommand;
import x0derek.homesPlugin.subcommands.DeleteSubCommand;
import x0derek.homesPlugin.subcommands.ListSubCommand;
import x0derek.homesPlugin.subcommands.TeleportSubCommand;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class HomeCommand implements CommandExecutor, TabCompleter {
    private HomesPlugin plugin;

    public HomeCommand(HomesPlugin plugin) {
        this.plugin = plugin;
    }
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (!(sender instanceof Player player)){
            sender.sendMessage(ChatColor.RED + "Only players can execute this command!");
            return true;
        }
        if (args.length == 0){
            sender.sendMessage(ChatColor.RED + "Usage: /home <subcommand> <name>");
            return true;
        }
        switch (args[0]) {
            case "create":
                new CreateSubCommand(plugin.getConfig(), plugin).execute(player, Arrays.copyOfRange(args, 1, args.length));
                break;
            case "list":
                new ListSubCommand(plugin.getConfig(), plugin).execute(player, Arrays.copyOfRange(args, 1, args.length));
                break;
            case "tp":
                new TeleportSubCommand(plugin.getConfig(), plugin).execute(player, Arrays.copyOfRange(args, 1, args.length));
                break;
            case "delete":
                new DeleteSubCommand(plugin.getConfig(), plugin).execute(player, Arrays.copyOfRange(args, 1, args.length));
                break;
            default:
                player.sendMessage(ChatColor.RED + "Unknown subcommand! Usage: /home <create/tp/list> <name>");
                break;
        }
        return true;
    }

    @Override
    public @Nullable List<String> onTabComplete(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (args.length == 1) {
            return List.of("create", "tp", "delete", "list");
        }
        if (args.length == 2 && args[0].equalsIgnoreCase("tp")) {
            var section = plugin.getConfig().getConfigurationSection("homes." + ((Player) sender).getName());
            if (section == null) return List.of();
            return new ArrayList<>(section.getKeys(false));
        }
        if (args.length == 2 && args[0].equalsIgnoreCase("delete")) {
            var section = plugin.getConfig().getConfigurationSection("homes." + ((Player) sender).getName());
            if (section == null) return List.of();
            return new ArrayList<>(section.getKeys(false));
        }
        return List.of();
    }
}
