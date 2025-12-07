package dev.spoyraz.gvp;

import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class LobbyCommand implements CommandExecutor {
    
    private final Main plugin;

    public LobbyCommand(Main plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("Bu komut sadece oyuncular tarafından kullanılabilir.");
            return true;
        }

        Player player = (Player) sender;
        
        // --- /setspawn Komutu Mantığı ---
        if (cmd.getName().equalsIgnoreCase("setspawn")) {
            if (!player.hasPermission("gvp.admin")) {
                 player.sendMessage("§cYetkiniz yok!");
                 return true;
            }
            
            // Konumu YML dosyasına kaydetme
            Location loc = player.getLocation();
            plugin.getConfig().set("spawn.world", loc.getWorld().getName());
            plugin.getConfig().set("spawn.x", loc.getX());
            plugin.getConfig().set("spawn.y", loc.getY());
            plugin.getConfig().set("spawn.z", loc.getZ());
            plugin.getConfig().set("spawn.yaw", loc.getYaw());
            plugin.getConfig().set("spawn.pitch", loc.getPitch());
            plugin.saveConfig();

            player.sendMessage("§aLobi noktası ayarlandı.");
            return true;
            
        } 
        
        // --- /lobby Komutu Mantığı ---
        else if (cmd.getName().equalsIgnoreCase("lobby")) {
            if (plugin.getConfig().contains("spawn.world")) {
                String worldName = plugin.getConfig().getString("spawn.world");
                double x = plugin.getConfig().getDouble("spawn.x");
                double y = plugin.getConfig().getDouble("spawn.y");
                double z = plugin.getConfig().getDouble("spawn.z");
                float yaw = (float) plugin.getConfig().getDouble("spawn.yaw");
                float pitch = (float) plugin.getConfig().getDouble("spawn.pitch");

                Location lobbyLoc = new Location(
                    plugin.getServer().getWorld(worldName), x, y, z, yaw, pitch
                );
                
                player.teleport(lobbyLoc);
                player.sendMessage("§bLobiye ışınlandınız.");
                
            } else {
                player.sendMessage("§cLobi noktası henüz ayarlanmamış.");
            }
            return true;
        }

        return false; 
    }
}