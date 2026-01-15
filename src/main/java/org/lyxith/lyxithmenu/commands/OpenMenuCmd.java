package org.lyxith.lyxithmenu.commands;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static org.lyxith.lyxithmenu.StuckPlayer.stuckPlayer;
import static org.lyxith.lyxithmenu.menu.MenuCreator.closeMenu;
import static org.lyxith.lyxithmenu.menu.MenuCreator.createMenu;

public class OpenMenuCmd {
    public final static List<UUID> menuOpened = new ArrayList<>();
    public static LiteralArgumentBuilder<CommandSourceStack> testMenu = Commands.literal("menu")
            .then(Commands.argument("theme", IntegerArgumentType.integer())
                    .executes(context -> {
                        int theme = IntegerArgumentType.getInteger(context,"theme");
                        if (!(context.getSource().getEntityOrException() instanceof Player) || theme < 1 || theme > 2) {
                            context.getSource().sendFailure(Component.literal("failed to open menu"));
                            return 0;
                        }
                        ServerPlayer player = context.getSource().getPlayerOrException();
                        UUID playerUUID = player.getUUID();
                        if (menuOpened.contains(playerUUID)) {
                            closeMenu(player);
                            context.getSource().sendSystemMessage(Component.literal("menu closed"));
                            return 1;
                        }
                        menuOpened.add(playerUUID);
                        stuckPlayer(player);
                        createMenu(player,theme);
                        context.getSource().sendSystemMessage(Component.literal("menu opened"));
                        return 1;
    }));
}
