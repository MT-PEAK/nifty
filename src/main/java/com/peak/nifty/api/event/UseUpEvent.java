package com.peak.nifty.api.event;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.world.World;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public interface UseUpEvent {
    Event<UseUpEvent> EVENT = EventFactory.createArrayBacked(UseUpEvent.class, events -> (player, world) -> {
        List<UseUpEvent> sortedEvents = new ArrayList<>(Arrays.asList(events));
        sortedEvents.sort(Comparator.comparingInt(UseUpEvent::getPriority));
        for (UseUpEvent event : sortedEvents) {
            event.onTeleport(player, world);
        }
    });

    default int getPriority() {
        return 1000;
    }

    void onTeleport(PlayerEntity player, World world);
}
