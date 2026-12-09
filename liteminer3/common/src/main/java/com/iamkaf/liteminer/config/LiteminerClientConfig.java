package com.iamkaf.liteminer.config;

import com.iamkaf.amber.api.functions.v1.PlayerFunctions;
import com.iamkaf.amber.api.platform.v1.Platform;
import com.iamkaf.liteminer.compat.Screens;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.HoverEvent;
import net.neoforged.neoforge.common.ModConfigSpec;

import java.nio.file.Path;
import java.util.function.UnaryOperator;

/**
 * Client settings for Liteminer 3, stored with Forge Config API Port in the format 3.x has always used. Replaces the
 * shared Konfig class on the lines that still ship Liteminer 3.
 */
public final class LiteminerClientConfig {
    /** The spec loaders register as the client config. */
    public final ModConfigSpec spec;

    public final ModConfigSpec.ConfigValue<KeyMode> keyMode;
    public final ModConfigSpec.ConfigValue<Boolean> showHUD;
    public final ModConfigSpec.ConfigValue<Double> hud_scale;

    public final ModConfigSpec.ConfigValue<Boolean> showHighlights;
    public final ModConfigSpec.ConfigValue<LineColor> highlightForegroundLineColor;
    public final ModConfigSpec.ConfigValue<LineColor> highlightSeeThroughLineColor;

    private static UnaryOperator<Screen> screenFactory;

    public static LiteminerClientConfig create() {
        return new LiteminerClientConfig(new ModConfigSpec.Builder());
    }

    public LiteminerClientConfig(ModConfigSpec.Builder builder) {
        keyMode = builder.translation("liteminer.config.key_mode")
                .comment(":)")
                .defineEnum("key_mode", KeyMode.HOLD);
        showHUD = builder.translation("liteminer.config.show_hud").comment(":)").define("show_hud", true);
        hud_scale = builder.translation("liteminer.config.hud_scale")
                .comment(":)")
                .defineInRange("hud_scale", 1d, 0.5d, 2d);

        showHighlights = builder.translation("liteminer.config.show_highlights")
                .comment("Show block highlights when veinmining")
                .define("show_highlights", true);

        highlightForegroundLineColor = builder.translation("liteminer.config.highlight_foreground_line_color")
                .comment(":)")
                .defineEnum("highlight_foreground_line_color", LineColor.WHITE);

        highlightSeeThroughLineColor = builder.translation("liteminer.config.highlight_see_through_line_color")
                .comment(":)")
                .defineEnum("highlight_see_through_line_color", LineColor.CYAN);

        spec = builder.build();
    }

    public KeyMode keyMode() {
        return keyMode.get();
    }

    // The highlight renderer applies its own alpha to these RGB colors.
    public int highlightForegroundLineColor() {
        return highlightForegroundLineColor.get().argb(0);
    }

    public int highlightSeeThroughLineColor() {
        return highlightSeeThroughLineColor.get().argb(0);
    }

    /** Sets how this loader builds the config screen. Loaders without one leave it unset. */
    public static void setScreenFactory(UnaryOperator<Screen> factory) {
        screenFactory = factory;
    }

    /** Opens the config screen over the current one, or points the player at the config folder. */
    public static void openScreen() {
        if (screenFactory != null) {
            Screens.openOverCurrent(screenFactory);
            return;
        }

        if (Minecraft.getInstance().player == null) {
            return;
        }
        Path configDirectory = Platform.getConfigFolder();
        Component message = Component.empty()
                .append(Component.literal("Liteminer's config screen is not available on this loader."))
                .append(Component.literal(" "))
                .append(Component.literal("[Open config folder]").withStyle(style -> style
                        .withUnderlined(true)
                        .withClickEvent(new ClickEvent.OpenFile(configDirectory))
                        .withHoverEvent(new HoverEvent.ShowText(Component.literal(configDirectory.toString())))));
        PlayerFunctions.sendMessage(Minecraft.getInstance().player, message);
    }
}
