package com.witherziby.revisedrespawn.event;

import com.witherziby.revisedrespawn.Config;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RespawnAnchorBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.event.entity.player.PlayerSetSpawnEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "revisedrespawn")
public class SpawnEventHandler {

    @SubscribeEvent
    public static void OnPlayerSetSpawn(PlayerSetSpawnEvent event) {
        BlockPos pos = event.getNewSpawn();
        if (pos == null) return;

        BlockState state = event.getEntity().level().getBlockState(pos);
        if (state == null) return;

        Block block = state.getBlock();

        if (Config.disableBed && block instanceof BedBlock) {
            event.setCanceled(true);
            event.getEntity().sendSystemMessage(Component.literal("Respawn point not set."));
        }

        if (Config.disableRespawnAnchor && block instanceof RespawnAnchorBlock) {
            event.setCanceled(true);
            event.getEntity().sendSystemMessage(Component.literal("Respawn point not set."));
        }
    }
}
