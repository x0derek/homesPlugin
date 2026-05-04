package x0derek.homesPlugin;

import org.bukkit.plugin.java.JavaPlugin;

import java.util.Objects;

public final class HomesPlugin extends JavaPlugin {

    @Override
    public void onEnable() {
        Objects.requireNonNull(getCommand("home")).setExecutor(new HomeCommand(this));
        Objects.requireNonNull(getCommand("home")).setTabCompleter(new HomeCommand(this));
    }
}
