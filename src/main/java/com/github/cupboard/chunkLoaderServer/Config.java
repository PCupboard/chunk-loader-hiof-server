package com.github.cupboard.chunkLoaderServer;

import com.github.cupboard.chunkLoaderServer.commands.SaveChunk;
import org.bukkit.Chunk;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitScheduler;

import java.io.File;
import java.util.Objects;

public final class Config extends JavaPlugin {

    private final File configFile = new File("chunkLoaderConfig.yml");

    @Override
    public void onEnable() {
        // Plugin startup logic
        saveDefaultConfig();
        new SaveChunk(this);
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
