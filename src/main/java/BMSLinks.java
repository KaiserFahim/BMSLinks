import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.event.Listener;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.ServerLinks;
import java.net.URI;
public final class BMSLinks extends JavaPlugin implements Listener {
 private void add(ServerLinks links,String name,String url) {
  if(links.getLinks().stream().noneMatch(x->x.getUrl().toString().equals(url))) links.addLink(name,URI.create(url));
 }
 private void apply() {
  ServerLinks links=getServer().getServerLinks();
  add(links,"Website","https://www.minecraftbangladesh.com/");
  add(links,"Discord","https://discord.gg/kNKcarsJSn");
  getServer().getOnlinePlayers().forEach(p->p.sendLinks(links));
 }
 public void onEnable(){getServer().getPluginManager().registerEvents(this,this);getServer().getScheduler().runTask(this,()->{apply();getLogger().info("Website and Discord server links registered.");});}
 @EventHandler public void join(PlayerJoinEvent e){getServer().getScheduler().runTaskLater(this,()->{if(e.getPlayer().isOnline()) apply();},20L);}
}
