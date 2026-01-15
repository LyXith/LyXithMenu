package org.lyxith.lyxithmenu.menu;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import static org.lyxith.lyxithmenu.commands.OpenMenuCmd.menuOpened;
import static org.lyxith.lyxithmenu.menu.DisplayEntityCreator.createDisplayEntity;
import static org.lyxith.lyxithmenu.menu.MenuInit.*;


public class MenuCreator {
    private static final float menuWidth = 3;
    private static final float menuHeight = 2 * menuWidth / 3;
    private static float iconSize;
    private static float iconSpacingX;
    private static float iconSpacingY;
    private static float menuEdge;
    private static final Map<UUID, List<Entity>> playerIconsMap = new ConcurrentHashMap<>();
    private static final Map<UUID, Entity> playerMenuMap = new ConcurrentHashMap<>();
    public static void createMenu(ServerPlayer player, Integer menuTheme) {
        Vec3 playerPos = player.position();
        double originPointX = playerPos.x;
        double originPointY = playerPos.y + player.getEyeHeight();
        double originPointZ = playerPos.z - 0.95;
        Vec3 originPoint = new Vec3(originPointX,originPointY,originPointZ);

        setMagicNumber(menuTheme);

        iconSize = menuWidth * Dis;
        iconSpacingX = menuWidth * Dsx;
        iconSpacingY = menuWidth * Dsy;
        menuEdge = menuWidth * De;

        Entity menuBackground = createDisplayEntity(player,"text",originPoint,menuWidth,menuHeight,0xffffffff);

        playerMenuMap.put(player.getUUID(), menuBackground);

        createIconGrid(player,originPoint);
    }
    private static void createIconGrid(Player player, Vec3 originPoint) {
        List<Entity> playerIconList = new ArrayList<>();
        int rows = 5;    // 行数
        int cols = 7;    // 列数

        // 计算起始位置（左上角第一个icon的位置）
        double startX = originPoint.x - (menuWidth / 2) + menuEdge + (iconSize / 2);
        double startY = originPoint.y + (menuHeight / 2) - menuEdge - (iconSize / 2);
        double z = originPoint.z + 0.0001;  // Z坐标增加防止z-fighting

        // 循环创建所有icon
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                // 计算当前icon的位置
                double iconX = startX + col * (iconSize + iconSpacingX);
                double iconY = startY - row * (iconSize + iconSpacingY);
                Vec3 iconPosition = new Vec3(iconX, iconY, z);

                Entity icon = createDisplayEntity(player, "text", iconPosition, iconSize, iconSize,0xff000000);

                playerIconList.add(icon);
            }
        }
        playerIconsMap.put(player.getUUID(),playerIconList);
    }

    public static Entity getIcon(Player player, int col,int row) {
        return playerIconsMap.get(player.getUUID()).get(row*5+col);
    }

    public static void closeMenu(ServerPlayer player) {
        UUID playerUUID = player.getUUID();
        if (menuOpened.contains(playerUUID)) {

            playerMenuMap.get(playerUUID).discard();
            playerMenuMap.remove(playerUUID);
            List<Entity> iconList = playerIconsMap.get(playerUUID);
            for (Entity entity : iconList) {
                entity.discard();
            }
            playerIconsMap.remove(playerUUID);
            menuOpened.remove(playerUUID);
        }
    }

    public static void closeMenuByUUID(UUID playerUUID) {
        if (menuOpened.contains(playerUUID)) {

            playerMenuMap.get(playerUUID).discard();
            playerMenuMap.remove(playerUUID);
            List<Entity> iconList = playerIconsMap.get(playerUUID);
            for (Entity entity : iconList) {
                entity.discard();
            }
            playerIconsMap.remove(playerUUID);
            menuOpened.remove(playerUUID);
        }
    }

    public static void closeAllMenu() {
        List<Entity> allIcons = new ArrayList<>();
        for (List<Entity> iconList : playerIconsMap.values()) {
            allIcons.addAll(iconList);
        }
        for (Entity icon : allIcons) {
            icon.discard();
        }

        List<Entity> menuList = new ArrayList<>(playerMenuMap.values());
        for (Entity menu : menuList) {
            menu.discard();
        }

        playerMenuMap.clear();
        playerIconsMap.clear();
    }
}
