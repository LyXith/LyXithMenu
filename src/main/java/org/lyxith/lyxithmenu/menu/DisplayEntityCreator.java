package org.lyxith.lyxithmenu.menu;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.FloatTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

public class DisplayEntityCreator {
    public static Entity createDisplayEntity(Player player, String type, Vec3 pos) {
        return createDisplayEntity(player,type,pos,1f,1f,0xffffffff);
    }

    public static Entity createDisplayEntity(Player player, String type, Vec3 pos, Float sizeX, Float sizeY, Integer color) {
        CompoundTag nbt = new CompoundTag();
        if (type.equals("text")) {
            nbt.putString("alignment", "center");
            nbt.putInt("background", color);
            nbt.putByte("default_background", (byte) 0);
            nbt.putInt("line_width", 200);
            nbt.putString("text", "　");
            CompoundTag transformation = new CompoundTag();
            ListTag leftRotation = new ListTag();
            leftRotation.add(FloatTag.valueOf(0.0f));
            leftRotation.add(FloatTag.valueOf(0.0f));
            leftRotation.add(FloatTag.valueOf(0.0f));
            leftRotation.add(FloatTag.valueOf(1.0f));
            transformation.put("left_rotation", leftRotation);
            transformation.put("right_rotation", leftRotation.copy());
            ListTag scale = new ListTag();
            scale.add(FloatTag.valueOf(4.0f * sizeX));
            scale.add(FloatTag.valueOf(4.0f * sizeY));
            scale.add(FloatTag.valueOf(0.0f));
            transformation.put("scale", scale);
            ListTag translation = new ListTag();
            translation.add(FloatTag.valueOf(-0.05f * sizeX));
            translation.add(FloatTag.valueOf(-0.5f * sizeY));
            translation.add(FloatTag.valueOf(-0.499f));
            transformation.put("translation", translation);

            nbt.put("transformation", transformation);
        }
        EntityType<?> entityType = switch (type) {
            case "block" -> EntityType.BLOCK_DISPLAY;
            case "text" -> EntityType.TEXT_DISPLAY;
            case "marker" -> EntityType.MARKER;
            default -> EntityType.ITEM_DISPLAY;
        };
        ServerLevel level = (ServerLevel) player.level();
        Entity loadedEntity = EntityType.loadEntityRecursive(entityType, nbt.copy(), level, EntitySpawnReason.COMMAND, entity -> {
            entity.setPos(pos);
            return entity;
        });
        level.addFreshEntity(loadedEntity);
        return loadedEntity;
    }

}
