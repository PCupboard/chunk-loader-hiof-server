package com.github.cupboard.chunkLoaderServer.commands;
import com.github.cupboard.chunkLoaderServer.Config;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;

public class SaveChunk implements CommandExecutor {
    private Config plugin;

    String playerName;
    int xCoordinate;
    int yCoordinate;

    public SaveChunk(Config plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String [] args) {

        playerName = args[0];
        xCoordinate = Integer.parseInt(args[1]);
        yCoordinate = Integer.parseInt(args[2]);

        FileConfiguration config = plugin.getConfig();


        return true;
    }
}
