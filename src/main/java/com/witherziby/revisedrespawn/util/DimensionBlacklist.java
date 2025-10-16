package com.witherziby.revisedrespawn.util;

import com.witherziby.revisedrespawn.Config;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class DimensionBlacklist {
    public static boolean isBlacklisted(Player player) {
        ResourceKey<Level> dimension = player.level().dimension();
        String id = dimension.location().toString();

        for (String blacklist : Config.blacklistedDimensionTypes) {
            if (blacklist.equals(id)) {
                return true;
            }
        }

        return false;
    }
}
