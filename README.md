# GeyserServerTransferPlugin

![image.png](image.png)

A plugin that allows Geyser Bedrock players to be transferred to another server via commands.

[English Description & Spigot Page is here!](https://www.spigotmc.org/resources/geyserservertransferplugin.123225/)

## How to Use

1. Run `/betransfer <ip> <port> (username)`
2. Bedrock Edition users will be transferred to the specified server.

## Permissions

* `GeyserServerTransferPlugin.command.betransfer` — Allows a player to transfer themselves to another server using the command.
* `GeyserServerTransferPlugin.command.betransferforce` — Allows a player to transfer another player to a specified server using the command.

## Backend Server

If you are using BungeeCord or Velocity, you must also install Floodgate on backend servers such as Spigot or Paper.

For more details, see the official Geyser documentation:

https://geysermc.org/wiki/floodgate/setup/#installing-floodgate-on-servers-behind-the-proxy

Starting with version 2.1.0, you can also install this plugin on the proxy itself, allowing it to work without Floodgate being installed on backend servers.

## Proxy Server

Since version 2.0.0, this plugin can also be used as a BungeeCord or Velocity plugin.

Commands and permissions are the same as the Spigot version.

## Java Edition

Java Edition players can achieve the same functionality using the following plugin:

[ServerRedirect](https://github.com/KaiKikuchi/ServerRedirect)