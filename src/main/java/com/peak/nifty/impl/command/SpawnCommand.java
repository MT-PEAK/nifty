package com.peak.nifty.impl.command;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import com.peak.nifty.api.event.TeleportToSpawnEvent;
import com.peak.nifty.api.event.bool.CanTeleportToSpawnEvent;
import com.peak.nifty.impl.NiftyConfig;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.command.CommandRegistryAccess;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;

public class SpawnCommand implements CommandRegistrationCallback {
    public void register(CommandDispatcher<ServerCommandSource> commandDispatcher, CommandRegistryAccess commandRegistryAccess, CommandManager.RegistrationEnvironment registrationEnvironment) {
        commandDispatcher.register(CommandManager.literal("spawn").executes(context -> {
            PlayerEntity player = context.getSource().getPlayer();

            if (player != null) {
                if (CanTeleportToSpawnEvent.EVENT.invoker().canTeleportToSpawn(player, player.getWorld())) {
                    player.teleport(player.getWorld().getSpawnPos().getX(), player.getWorld().getSpawnPos().getY(), player.getWorld().getSpawnPos().getZ(), false);
                    TeleportToSpawnEvent.EVENT.invoker().onTeleport(player, player.getWorld());
                }
            }

            return Command.SINGLE_SUCCESS;
        }).requires(serverCommandSource -> NiftyConfig.canUseSpawn));
    }
}
