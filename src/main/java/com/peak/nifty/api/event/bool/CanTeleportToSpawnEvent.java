package com.peak.nifty.api.event.bool;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.world.World;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public interface CanTeleportToSpawnEvent {
    Event<CanTeleportToSpawnEvent> EVENT = EventFactory.createArrayBacked(CanTeleportToSpawnEvent.class, events -> (player, world) -> {
        List<CanTeleportToSpawnEvent> sortedEvents = new ArrayList<>(Arrays.asList(events));
        sortedEvents.sort(Comparator.comparingInt(CanTeleportToSpawnEvent::getPriority));
        for (CanTeleportToSpawnEvent event : sortedEvents) {
            return event.canTeleportToSpawn(player, world);
        }

        return true;
    });

    default int getPriority() {
        return 1000;
    }

    boolean canTeleportToSpawn(PlayerEntity player, World world);
}
