package com.aidean.casinoplugin;

import net.milkbowl.vault.economy.Economy;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.plugin.java.JavaPlugin;

public class CasinoPlugin extends JavaPlugin {
    private Economy economy;
    private GUIManager guiManager;

    @Override
    public void onEnable() {
        if (!setupEconomy()) {
            getLogger().severe("Vault not found! Disabling plugin.");
            getServer().getPluginManager().disablePlugin(this);
            return;
        }

        guiManager = new GUIManager(this);
        getCommand("casino").setExecutor(new CasinoCommand(this, guiManager));
        getServer().getPluginManager().registerEvents(guiManager, this);

        getLogger().info("SnipezCasino v1.1.2 Enabled!");
        getLogger().info("Economy system connected: " + economy.getName());
        getLogger().info("All games available through /casino menu!");
    }

    @Override
    public void onDisable() {
        if (guiManager != null) {
            guiManager.getCoinflipManager().clearAll();
        }
        getLogger().info("SnipezCasino Disabled!");
    }

    private boolean setupEconomy() {
        if (getServer().getPluginManager().getPlugin("Vault") == null) {
            return false;
        }
        
        RegisteredServiceProvider<Economy> rsp = getServer().getServicesManager().getRegistration(Economy.class);
        if (rsp == null) {
            return false;
        }
        
        economy = rsp.getProvider();
        return economy != null;
    }

    public Economy getEconomy() {
        return economy;
    }
    
    public GUIManager getGUIManager() {
        return guiManager;
    }
}
