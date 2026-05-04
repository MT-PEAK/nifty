package com.peak.nifty.impl.command;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import com.peak.nifty.api.event.bool.CanTeleportUpEvent;
import com.peak.nifty.impl.NiftyConfig;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.command.CommandRegistryAccess;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class UpCommand implements CommandRegistrationCallback {
    public void register(CommandDispatcher<ServerCommandSource> commandDispatcher, CommandRegistryAccess commandRegistryAccess, CommandManager.RegistrationEnvironment registrationEnvironment) {
        commandDispatcher.register(CommandManager.literal("up").executes(context -> {
            PlayerEntity player = context.getSource().getPlayer();

            if (player != null) {
                World world = player.getWorld();
                BlockPos target = null;

                if (world != null) {
                    for (int i = player.getBlockY(); i < world.getTopY(); i++) {
                        BlockPos targetedPos = new BlockPos(player.getBlockPos().getX(), i, player.getBlockPos().getZ());

                        if (world.getBlockState(targetedPos).isIn(BlockTags.AIR) && world.getBlockState(targetedPos.up()).isIn(BlockTags.AIR)) {
                            target = new BlockPos(player.getBlockPos().getX(), i, player.getBlockPos().getZ());
                        }
                    }

                    if (target != null) {
                        if (CanTeleportUpEvent.EVENT.invoker().canUseTop(player, world)) {
                            player.teleport(target.getX() + 0.5f, target.getY(), target.getZ() + 0.5f, false);
                        }
                    }
                }
            }
            return Command.SINGLE_SUCCESS;
        }).requires(serverCommandSource -> NiftyConfig.canUseUp));
    }
}
