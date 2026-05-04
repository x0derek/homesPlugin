package x0derek.homesPlugin;

import org.bukkit.entity.Player;

public interface SubCommand {
    void execute(Player player, String[] args);
}