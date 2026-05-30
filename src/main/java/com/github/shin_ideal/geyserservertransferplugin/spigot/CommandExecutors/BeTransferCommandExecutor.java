package com.github.shin_ideal.geyserservertransferplugin.spigot.CommandExecutors;

import com.github.shin_ideal.geyserservertransferplugin.spigot.GeyserServerTransferPlugin;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.geysermc.floodgate.api.FloodgateApi;
import org.geysermc.floodgate.api.player.FloodgatePlayer;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.UUID;

public class BeTransferCommandExecutor implements CommandExecutor {

    private final GeyserServerTransferPlugin Instance;

    public BeTransferCommandExecutor() {
        Instance = GeyserServerTransferPlugin.getInstance();
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length < 2) {
            sendHowToUse(sender);
            return true;
        } else {
            String ip = args[0];
            int port;
            try {
                port = Integer.parseInt(args[1]);
            } catch (NumberFormatException exception) {
                sender.sendMessage(ChatColor.RED + "Syntax Error");
                sendHowToUse(sender);
                return true;
            }
            Player player;
            if (args.length > 2) {
                if (!sender.hasPermission("GeyserServerTransferPlugin.command.betransferforce")) {
                    sender.sendMessage(ChatColor.RED + "Have No Permission");
                    return true;
                }
                player = Bukkit.getPlayer(args[2]);
            } else {
                if (!(sender instanceof Player)) {
                    sender.sendMessage(ChatColor.RED + "Player Only Command");
                    sendHowToUse(sender);
                    return true;
                }
                player = (Player) sender;
            }
            if (player == null) {
                sender.sendMessage("Player Not Found");
                return true;
            }
            UUID uuid = player.getUniqueId();
            if (Instance.isFloodgateMode()) {
                FloodgatePlayer floodgatePlayer = FloodgateApi.getInstance().getPlayer(uuid);
                if (floodgatePlayer == null) {
                    sender.sendMessage(ChatColor.RED + "Bedrock User Only Command");
                    sendPluginMessage(player, args);
                    return true;
                }
                return floodgatePlayer.transfer(ip, port);
            } else {
                sendPluginMessage(player, args);
                return true;
            }
        }
    }

    private void sendHowToUse(CommandSender sender) {
        sender.sendMessage("/betransfer <ip> <port> <name>");
    }

    private void sendPluginMessage(Player player, String[] args) {
        ByteArrayOutputStream stream = new ByteArrayOutputStream();
        DataOutputStream out = new DataOutputStream(stream);
        try {
            out.writeUTF("betransfer");
            out.writeUTF(player.getUniqueId().toString());
            String sendArgs = "";
            for (String arg : args) {
                sendArgs += arg + " ";
            }
            sendArgs = sendArgs.substring(0, sendArgs.length() - 1);
            out.writeUTF(sendArgs);
            player.sendPluginMessage(Instance, "betransfer:transfer", stream.toByteArray());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
