package com.github.cupboard.chunkLoaderServer;

import org.bukkit.Chunk;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.scheduler.BukkitScheduler;

import java.util.Objects;

import static org.bukkit.Bukkit.getScheduler;
import static org.bukkit.Bukkit.getServer;

public class ChunkLoader implements Listener {

    private Chunk chunk;
    private final BukkitScheduler scheduler = getServer().getScheduler();
    private final Config plugin;

    public ChunkLoader(Config plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onPlayerQuit(PlayerQuitEvent quitEvent) {

        // Getting the chunk which you want to force load
        chunk = Objects.requireNonNull(getServer().getWorld("world")).getChunkAt(14009, -9909);

        // If this specific player quits the server, force load the chunk.
        if (quitEvent.getPlayer().getName().equals("GetDerpified1")) { chunk.setForceLoaded(true); }

        //
        scheduler.runTaskLater(plugin, () -> chunk.setForceLoaded(false), 300L);
    }
}
