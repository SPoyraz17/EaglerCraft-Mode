package dev.spoyraz.gvp;

import org.bukkit.command.CommandExecutor;
import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin {

    @Override
    public void onEnable() {
        getLogger().info("wss://SPoyraz.eagler.host için eklenti aktif edildi!");
        
        // Komutları kaydetme
        CommandExecutor lobbyExecutor = new LobbyCommand(this); 
        getCommand("setspawn").setExecutor(lobbyExecutor);
        getCommand("lobby").setExecutor(lobbyExecutor);
        
        saveDefaultConfig(); 
    }

    @Override
    public void onDisable() {
        getLogger().info("wss://SPoyraz.eagler.host için eklenti devre dışı bırakıldı.");
    }
}