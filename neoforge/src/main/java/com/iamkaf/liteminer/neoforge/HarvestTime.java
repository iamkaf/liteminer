package com.iamkaf.liteminer.neoforge;

import com.iamkaf.liteminer.Liteminer;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

/**
 * Applies Increased Harvesting Time. NeoForge mines through Player#getDestroySpeed(BlockState, BlockPos), which posts
 * {@link PlayerEvent.BreakSpeed} instead of reaching the vanilla Player#getDestroySpeed(BlockState) that Fabric hooks.
 */
final class HarvestTime {
    private HarvestTime() {
    }

    static void register() {
        NeoForge.EVENT_BUS.addListener(HarvestTime::onBreakSpeed);
    }

    private static void onBreakSpeed(PlayerEvent.BreakSpeed event) {
        event.setNewSpeed(Liteminer.scaleBreakSpeed(event.getEntity(), event.getNewSpeed()));
    }
}
