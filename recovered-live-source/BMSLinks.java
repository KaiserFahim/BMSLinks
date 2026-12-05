/*
 * Decompiled with CFR 0.152.
 */
import java.net.URI;
import org.bukkit.ServerLinks;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;

public final class BMSLinks
extends JavaPlugin
implements Listener {
    private void add(ServerLinks serverLinks, String string, String string2) {
        if (serverLinks.getLinks().stream().noneMatch(serverLink -> serverLink.getUrl().toString().equals(string2))) {
            serverLinks.addLink(string, URI.create(string2));
        }
    }

    private void apply() {
        ServerLinks serverLinks = this.getServer().getServerLinks();
        this.add(serverLinks, "Website", "https://www.minecraftbangladesh.com/");
        this.add(serverLinks, "Discord", "https://discord.gg/kNKcarsJSn");
        this.getServer().getOnlinePlayers().forEach(player -> player.sendLinks(serverLinks));
    }

    public void onEnable() {
        this.getServer().getPluginManager().registerEvents((Listener)this, (Plugin)this);
        this.getServer().getScheduler().runTask((Plugin)this, () -> {
            this.apply();
            this.getLogger().info("Website and Discord server links registered.");
        });
    }

    @EventHandler
    public void join(PlayerJoinEvent playerJoinEvent) {
        this.getServer().getScheduler().runTaskLater((Plugin)this, () -> {
            if (playerJoinEvent.getPlayer().isOnline()) {
                this.apply();
            }
        }, 20L);
    }
}

