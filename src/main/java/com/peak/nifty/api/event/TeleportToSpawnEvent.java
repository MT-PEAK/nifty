package com.peak.nifty.api.event;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.world.World;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public interface TeleportToSpawnEvent {
    Event<TeleportToSpawnEvent> EVENT = EventFactory.createArrayBacked(TeleportToSpawnEvent.class, events -> (player, world) -> {
        List<TeleportToSpawnEvent> sortedEvents = new ArrayList<>(Arrays.asList(events));
        sortedEvents.sort(Comparator.comparingInt(TeleportToSpawnEvent::getPriority));
        for (TeleportToSpawnEvent event : sortedEvents) {
            event.onTeleport(player, world);
        }
    });

    default int getPriority() {
        return 1000;
    }

    void onTeleport(PlayerEntity player, World world);
}
