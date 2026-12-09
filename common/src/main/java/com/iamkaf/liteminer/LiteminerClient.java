package com.iamkaf.liteminer;

import com.iamkaf.amber.api.event.v1.events.common.client.ClientCommandEvents;
import com.iamkaf.amber.api.event.v1.events.common.client.ClientTickEvents;
import com.iamkaf.amber.api.event.v1.events.common.client.InputEvents;
import com.iamkaf.amber.api.registry.v1.KeybindHelper;
import com.iamkaf.liteminer.api.shape.LiteminerShape;
import com.iamkaf.liteminer.api.shape.LiteminerShapes;
import com.iamkaf.liteminer.compat.BlockOutlines;
import com.iamkaf.liteminer.compat.HudCompat;
import com.iamkaf.liteminer.compat.KeyMappings;
import com.iamkaf.liteminer.config.LiteminerClientConfig;
import com.iamkaf.liteminer.networking.C2SVeinmineKeybindChange;
import com.iamkaf.liteminer.networking.LiteminerNetwork;
import com.iamkaf.liteminer.rendering.BlockHighlightRenderer;
import com.iamkaf.liteminer.rendering.HUD;
import com.iamkaf.liteminer.shapes.Cycler;
//? if >=26.4 {
import net.minecraft.commands.arguments.IntegerArgument;
//?} else {
/*import com.mojang.brigadier.arguments.IntegerArgumentType;
*///?}
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.commands.Commands;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.HitResult;

import java.util.HashSet;

public class LiteminerClient {
    public static final int PACKET_DELAY = 125;
    public static final KeyMapping KEY_MAPPING =
            KeyMappings.graveAccent("key.liteminer.veinmine", Constants.resource(Constants.MOD_ID));
    public static final LiteminerClientConfig CONFIG = LiteminerClientConfig.create();
    public static HashSet<BlockPos> selectedBlocks = new HashSet<>();
    public static Cycler<LiteminerShape> shapes = new Cycler<>(LiteminerShapes.all());
    private static boolean currentState = false;
    private static long lastChange = System.currentTimeMillis();
    private static boolean pendingConfigScreenOpen;

    public static void init() {
        com.iamkaf.liteminer.networking.ClientLiteminerDoctor.initialize();
        KeybindHelper.register(KEY_MAPPING);
        ClientTickEvents.END_CLIENT_TICK.register(LiteminerClient::onPostTick);
        HudCompat.register(HUD::onRenderHUD);
        InputEvents.MOUSE_SCROLL_PRE.register(HUD::onMouseScroll);
        BlockOutlines.register(BlockHighlightRenderer::renderLiteminerHighlight);
        ClientCommandEvents.EVENT.register((dispatcher, registryAccess) ->
                dispatcher.register(Commands.literal("liteminer")
                        .executes(context -> openConfigCommand())
                        .then(Commands.literal("config")
                                .executes(context -> openConfigCommand()))
                        .then(Commands.literal("shape")
                                .then(Commands.literal("set")
                                        // From 26.4, commands accept only Minecraft's own argument types.
                                        //? if >=26.4 {
                                        .then(Commands.argument("index", IntegerArgument.integer(0))
                                                .executes(context -> setShapeCommand(
                                                        IntegerArgument.getInteger(context, "index")
                                                )))))));
                                        //?} else {
                                        /*.then(Commands.argument("index", IntegerArgumentType.integer(0))
                                                .executes(context -> setShapeCommand(
                                                        IntegerArgumentType.getInteger(context, "index")
                                                )))))));
                                        *///?}
    }

    public static void onPostTick() {
        openPendingConfigScreen();
        com.iamkaf.liteminer.networking.ClientHandshake.tick();
        if (Minecraft.getInstance().player == null) return;

        if ((System.currentTimeMillis() - getLastChange()) < PACKET_DELAY) {
            return;
        }

        switch (CONFIG.keyMode()) {
            case HOLD -> {
                // Hold mode reads the key state. Drop its presses, or a switch to Toggle mode would replay them.
                while (KEY_MAPPING.consumeClick()) {
                }
                var newState = KEY_MAPPING.isDown();

                if (newState == currentState) {
                    return;
                }

                LiteminerNetwork.sendToServer(new C2SVeinmineKeybindChange(newState, shapes.getCurrentIndex()));
                currentState = newState;
            }
            case TOGGLE -> {
                if (KEY_MAPPING.consumeClick()) {
                    var newState = !currentState;

                    LiteminerNetwork.sendToServer(new C2SVeinmineKeybindChange(newState, shapes.getCurrentIndex()));
                    currentState = newState;
                }
            }
        }
    }

    public static void resetInput() {
        currentState = false;
        selectedBlocks.clear();
    }

    /** Whether the player has enabled the local selection preview. */
    public static boolean isPreviewActive() {
        return currentState;
    }

    public static boolean isVeinMining() {
        return currentState && com.iamkaf.liteminer.networking.ClientHandshake.allowsMining();
    }

    public static long getLastChange() {
        return lastChange;
    }

    public static void setLastChange(long lastChange) {
        LiteminerClient.lastChange = lastChange;
    }

    public static boolean isTargetingABlock() {
        HitResult result = Minecraft.getInstance().hitResult;
        return result != null && result.getType() == HitResult.Type.BLOCK;
    }

    public static void openConfigScreen() {
        pendingConfigScreenOpen = true;
    }

    private static void openPendingConfigScreen() {
        if (!pendingConfigScreenOpen) {
            return;
        }

        pendingConfigScreenOpen = false;
        LiteminerClientConfig.openScreen();
    }

    private static int openConfigCommand() {
        openConfigScreen();
        return 1;
    }

    private static int setShapeCommand(int index) {
        shapes.setCurrentIndex(index);
        LiteminerNetwork.sendToServer(new C2SVeinmineKeybindChange(currentState, shapes.getCurrentIndex()));
        return 1;
    }
}
