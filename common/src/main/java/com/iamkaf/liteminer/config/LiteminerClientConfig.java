package com.iamkaf.liteminer.config;

import com.iamkaf.konfig.api.v1.ConfigBuilder;
import com.iamkaf.konfig.api.v1.ConfigMigrationContext;
import com.iamkaf.konfig.api.v1.ConfigScope;
import com.iamkaf.konfig.api.v1.ConfigValue;
import com.iamkaf.konfig.api.v1.Konfig;
import com.iamkaf.konfig.api.v1.KonfigClientScreens;
import com.iamkaf.konfig.api.v1.SyncMode;
import com.iamkaf.liteminer.Constants;
import com.iamkaf.liteminer.compat.Screens;

/**
 * Client settings, stored with Konfig. Lines that still ship Liteminer 3 replace this class with the Forge Config API
 * Port one in {@code liteminer3/}.
 */
public final class LiteminerClientConfig {
    public final ConfigValue<String> keyMode;
    public final ConfigValue<Boolean> showHUD;
    public final ConfigValue<Double> hud_scale;

    public final ConfigValue<Boolean> showHighlights;
    public final ConfigValue<Integer> highlightForegroundLineColor;
    public final ConfigValue<Integer> highlightSeeThroughLineColor;

    /** Builds the client config and registers it with Konfig. */
    public static LiteminerClientConfig create() {
        ConfigBuilder builder = Konfig.builder(Constants.MOD_ID, "client")
                .scope(ConfigScope.CLIENT)
                .syncMode(SyncMode.NONE)
                .fileName("liteminer-client.toml")
                .schemaVersion(1)
                .migrate(0, context -> {
                    context.rename("key_mode", "controls.key_mode");
                    context.rename("show_hud", "hud.show_hud");
                    context.rename("hud_scale", "hud.hud_scale");
                    context.rename("show_highlights", "highlights.show_highlights");
                    context.remove("highlight_color_transition");
                    context.rename("highlight_foreground_line_color", "highlights.highlight_foreground_line_color");
                    context.rename("highlight_see_through_line_color", "highlights.highlight_see_through_line_color");
                    context.remove("highlights.highlight_color_transition");
                    migrateLineColor(context, "highlights.highlight_foreground_line_color", "#F9FFFE");
                    migrateLineColor(context, "highlights.highlight_see_through_line_color", "#169C9C");
                })
                .comment("Client-only Liteminer settings for controls, HUD, and rendering.")
                .info(info -> info
                        .headerKey("liteminer.config.info.client.header")
                        .inlineTextKey("liteminer.config.info.client.text")
                        .urlKey("liteminer.config.info.report_issue", "https://github.com/iamkaf/liteminer"));
        LiteminerClientConfig config = new LiteminerClientConfig(builder);
        builder.build();
        return config;
    }

    private static void migrateLineColor(ConfigMigrationContext context, String path, String fallback) {
        String value;
        try {
            value = context.string(path);
        } catch (RuntimeException ignored) {
            context.set(path, fallback);
            return;
        }

        if (value == null) {
            return;
        }
        context.set(path, lineColorToHex(value, fallback));
    }

    private static String lineColorToHex(String value, String fallback) {
        String normalized = value.trim();
        if (normalized.startsWith("#") || normalized.regionMatches(true, 0, "0x", 0, 2)) {
            return normalized;
        }

        return switch (normalized.toUpperCase().replace('-', '_').replace(' ', '_')) {
            case "WHITE" -> "#F9FFFE";
            case "ORANGE" -> "#F9801D";
            case "MAGENTA" -> "#C74EBD";
            case "LIGHT_BLUE" -> "#3AB3DA";
            case "YELLOW" -> "#FED83D";
            case "LIME" -> "#80C71F";
            case "PINK" -> "#F38BAA";
            case "GRAY" -> "#474F52";
            case "LIGHT_GRAY" -> "#9D9D97";
            case "CYAN" -> "#169C9C";
            case "PURPLE" -> "#8932B8";
            case "BLUE" -> "#3C44AA";
            case "BROWN" -> "#835432";
            case "GREEN" -> "#5E7C16";
            case "RED" -> "#B02E26";
            case "BLACK" -> "#1D1D21";
            default -> fallback;
        };
    }

    private LiteminerClientConfig(ConfigBuilder builder) {
        builder.push("controls")
                .categoryComment("Local input behavior for activating vein mining.")
                .categoryInfo(info -> info
                        .headerKey("liteminer.config.info.controls.header")
                        .inlineTextKey("liteminer.config.info.controls.text"))
                .header("Controls");
        keyMode = builder.dropdown("key_mode", KeyMode.HOLD.name(), options -> options
                        .option(KeyMode.HOLD.name(), "Hold", option -> option.tooltip("Hold the vein mining key to stay active."))
                        .option(KeyMode.TOGGLE.name(), "Toggle", option -> option.tooltip("Press the vein mining key to switch on or off.")))
                .comment("Controls how the vein mining keybind activates vein mining.")
                .info(info -> info.inlineTextKey("liteminer.config.key_mode.info"))
                .clientOnly()
                .build();
        builder.pop();

        builder.push("hud")
                .categoryComment("Client HUD text shown while vein mining.")
                .categoryInfo(info -> info
                        .headerKey("liteminer.config.info.hud.header")
                        .inlineTextKey("liteminer.config.info.hud.text"))
                .header("HUD");
        showHUD = builder.bool("show_hud", true)
                .comment("Shows selected block count and current vein mining shape on the HUD.")
                .info(info -> info.inlineTextKey("liteminer.config.show_hud.info"))
                .clientOnly()
                .build();
        hud_scale = builder.doubleRange("hud_scale", 1d, 0.5d, 2d)
                .comment("Scales Liteminer HUD text.")
                .info(info -> info.inlineTextKey("liteminer.config.hud_scale.info"))
                .clientOnly()
                .build();
        builder.pop();

        builder.push("highlights")
                .categoryComment("Client block outline rendering for selected vein mining blocks.")
                .categoryInfo(info -> info
                        .headerKey("liteminer.config.info.highlights.header")
                        .inlineTextKey("liteminer.config.info.highlights.text"))
                .header("Highlights");
        showHighlights = builder.bool("show_highlights", true)
                .comment("Shows block highlights when vein mining.")
                .info(info -> info.inlineTextKey("liteminer.config.show_highlights.info"))
                .clientOnly()
                .build();

        highlightForegroundLineColor = builder.colorRgb("highlight_foreground_line_color", 0xF9FFFE)
                .comment("Color used for normal visible highlight lines.")
                .info(info -> info.inlineTextKey("liteminer.config.highlight_foreground_line_color.info"))
                .clientOnly()
                .build();

        highlightSeeThroughLineColor = builder.colorRgb("highlight_see_through_line_color", 0x169C9C)
                .comment("Color used for see-through highlight lines.")
                .info(info -> info.inlineTextKey("liteminer.config.highlight_see_through_line_color.info"))
                .clientOnly()
                .build();
        builder.pop();
    }

    public KeyMode keyMode() {
        return KeyMode.valueOf(keyMode.get());
    }

    public int highlightForegroundLineColor() {
        return highlightForegroundLineColor.get();
    }

    public int highlightSeeThroughLineColor() {
        return highlightSeeThroughLineColor.get();
    }

    /** Opens the config screen over the current one. */
    public static void openScreen() {
        Screens.openOverCurrent(parent -> KonfigClientScreens.create(Constants.MOD_ID, parent));
    }
}
