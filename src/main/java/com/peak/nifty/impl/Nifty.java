package com.peak.nifty.impl;

import com.peak.nifty.impl.command.SpawnCommand;
import com.peak.nifty.impl.command.UpCommand;
import eu.midnightdust.lib.config.MidnightConfig;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Nifty implements ModInitializer {
	public static final String MOD_ID = "nifty";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public void onInitialize() {
        CommandRegistrationCallback.EVENT.register(new SpawnCommand());
        CommandRegistrationCallback.EVENT.register(new UpCommand());

        MidnightConfig.init(MOD_ID, NiftyConfig.class);

		LOGGER.info("Hello Fabric world!");
	}

    public static Identifier id(String paht) {
        return Identifier.of(MOD_ID, paht);
    }
}