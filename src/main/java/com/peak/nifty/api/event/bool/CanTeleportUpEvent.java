package com.peak.nifty.api.event.bool;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.world.World;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public interface CanTeleportUpEvent {
    Event<CanTeleportUpEvent> EVENT = EventFactory.createArrayBacked(CanTeleportUpEvent.class, events -> (player, world) -> {
        List<CanTeleportUpEvent> sortedEvents = new ArrayList<>(Arrays.asList(events));
        sortedEvents.sort(Comparator.comparingInt(CanTeleportUpEvent::getPriority));
        for (CanTeleportUpEvent event : sortedEvents) {
            return event.canUseTop(player, world);
        }

        return true;
    });

    default int getPriority() {
        return 1000;
    }

    boolean canUseTop(PlayerEntity player, World world);
}
