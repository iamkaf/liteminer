package com.iamkaf.liteminer;

import com.iamkaf.liteminer.compat.OpacCompat;
import com.iamkaf.liteminer.config.LiteminerConfig;
import com.iamkaf.liteminer.event.Events;
import com.iamkaf.liteminer.networking.LiteminerNetwork;
import com.iamkaf.liteminer.api.shape.LiteminerShapes;
import com.iamkaf.liteminer.shapes.ShapelessWalker;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public final class Liteminer {
    public static final String MOD_ID = Constants.MOD_ID;
    public static final Logger LOGGER = Constants.LOG;
    public static final LiteminerConfig CONFIG = LiteminerConfig.create();
    public static Liteminer instance;

    public Map<UUID, LiteminerPlayerState> playerStateMap = new HashMap<>();

    public Liteminer() {
        Liteminer.instance = this;
    }

    public static void init() {
        LOGGER.info("Litemining, from poppies to deepslate.");

        LiteminerNetwork.init();
        Events.init();
        OpacCompat.init();
    }

    /**
     * Creates resource location in the mod namespace with the given path.
     */
    public static net.minecraft.resources.Identifier resource(String path) {
        return Constants.resource(path);
    }

    public static float getScaledBreakSpeedModifier(int blockCount) {
        if (blockCount <= 1) {
            return 1f;
        }

        float modifier = CONFIG.harvestTimePerBlockModifier.get().floatValue();
        float extraBlockPenalty = (blockCount - 1) * modifier * 0.1f;

        return 1f / (1f + extraBlockPenalty);
    }

    public static int getSelectedBlockCount(Level level, Player player, int shapeIndex) {
        BlockPos origin = ShapelessWalker.raytrace(level, player).getBlockPos();
        return LiteminerShapes.byIndex(shapeIndex)
                .orElseThrow()
                .walk(level, player, origin)
                .size();
    }

    public LiteminerPlayerState getPlayerState(ServerPlayer player) {
        return playerStateMap.computeIfAbsent(player.getUUID(), LiteminerPlayerState::new);
    }

    /** Reads the player's state without creating one, so lookups don't keep state for players who never vein mine. */
    public @Nullable LiteminerPlayerState peekPlayerState(ServerPlayer player) {
        return playerStateMap.get(player.getUUID());
    }

    public void onKeymappingStateChange(ServerPlayer player, boolean keybindState, int shape) {
        var playerState = getPlayerState(player);
        playerState.setKeymappingState(keybindState);
        playerState.setShape(shape);
    }

    /**
     * Slows a player's break speed by the size of their vein mining selection when Increased Harvesting Time is on.
     * The server reads the player's synced key state; the client predicts with its own key state and shape.
     */
    public static float scaleBreakSpeed(Player player, float speed) {
        if (!CONFIG.harvestTimePerBlockModifierEnabled.get()) {
            return speed;
        }

        //? if >=1.20 {
        Level level = player.level();
        //?} else {
        /*Level level = player.level;
        *///?}
        if (!level.isClientSide()) {
            LiteminerPlayerState playerState = instance.peekPlayerState((ServerPlayer) player);
            if (playerState != null && playerState.getKeymappingState()) {
                return speed * getScaledBreakSpeedModifier(getSelectedBlockCount(level, player, playerState.getShape()));
            }
        } else if (LiteminerClient.isVeinMining()) {
            return speed * getScaledBreakSpeedModifier(
                    getSelectedBlockCount(level, player, LiteminerClient.shapes.getCurrentIndex())
            );
        }
        return speed;
    }
}
