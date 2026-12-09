package com.iamkaf.liteminer.forge;

import com.iamkaf.liteminer.Liteminer;
import net.minecraftforge.event.entity.player.PlayerEvent;

/**
 * Applies Increased Harvesting Time. Forge mines through its own position-aware break speed method, which posts
 * {@link PlayerEvent.BreakSpeed} instead of reaching the vanilla Player#getDestroySpeed(BlockState) that Fabric hooks.
 */
final class HarvestTime {
    private HarvestTime() {
    }

    static void register() {
        //? if >=1.21.6 {
        PlayerEvent.BreakSpeed.BUS.addListener(HarvestTime::onBreakSpeed);
        //?} else {
        /*net.minecraftforge.common.MinecraftForge.EVENT_BUS.addListener(HarvestTime::onBreakSpeed);
        *///?}
    }

    private static void onBreakSpeed(PlayerEvent.BreakSpeed event) {
        //? if >=1.19 {
        var player = event.getEntity();
        //?} else {
        /*var player = event.getPlayer();
        *///?}
        event.setNewSpeed(Liteminer.scaleBreakSpeed(player, event.getNewSpeed()));
    }
}
