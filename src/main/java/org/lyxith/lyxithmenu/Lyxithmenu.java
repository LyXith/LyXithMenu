package org.lyxith.lyxithmenu;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;

import static org.lyxith.lyxithmenu.commands.OpenMenuCmd.testMenu;
import static org.lyxith.lyxithmenu.menu.MenuCreator.*;

public class Lyxithmenu implements ModInitializer {
    @Override
    public void onInitialize() {

        CommandRegistrationCallback.EVENT.register(((dispatcher, commandBuildContext, commandSelection) -> dispatcher.register(testMenu)));

        ServerLifecycleEvents.SERVER_STOPPING.register((server -> closeAllMenu()));

        ServerPlayConnectionEvents.DISCONNECT.register((handler, server) -> {
            closeMenuByUUID(handler.player.getUUID());
        });
    }
}
