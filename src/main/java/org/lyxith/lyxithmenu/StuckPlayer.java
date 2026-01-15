package org.lyxith.lyxithmenu;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.phys.Vec3;

public class StuckPlayer {
    public static void stuckPlayer(ServerPlayer player) {
        stuckPlayer(player, 0, 180);
    }

    public static void stuckPlayer(ServerPlayer player, float xRot, float yRot) {
        player.setDeltaMovement(Vec3.ZERO);

        Vec3 pos = player.position();

        player.connection.teleport(pos.x,pos.y,pos.z,yRot,xRot);
        player.setYRot(yRot);
        player.setXRot(xRot);
        player.setOnGround(true);
        player.connection.resetPosition();
    }
}
