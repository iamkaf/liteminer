package com.iamkaf.liteminer.config;

import net.neoforged.neoforge.common.ModConfigSpec;

/**
 * Common settings for Liteminer 3, stored with Forge Config API Port in the format 3.x has always used. Replaces the
 * shared Konfig class on the lines that still ship Liteminer 3.
 */
public final class LiteminerConfig {
    /** The spec loaders register as the common config. */
    public final ModConfigSpec spec;
    public final ModConfigSpec.ConfigValue<Boolean> requireCorrectToolEnabled;
    public final ModConfigSpec.ConfigValue<Boolean> preventToolBreaking;
    public final ModConfigSpec.ConfigValue<Integer> blockBreakLimit;
    public final ModConfigSpec.ConfigValue<Boolean> harvestTimePerBlockModifierEnabled;
    public final ModConfigSpec.ConfigValue<Double> harvestTimePerBlockModifier;
    public final ModConfigSpec.ConfigValue<Boolean> foodExhaustionEnabled;
    public final ModConfigSpec.ConfigValue<Double> foodExhaustion;
    public final ModConfigSpec.ConfigValue<Boolean> allowVeinMiningAtZeroHunger;
    public final ModConfigSpec.ConfigValue<Boolean> distinguishGrownCrops;
    public final ModConfigSpec.ConfigValue<Boolean> matchDeepslateOreVariants;
    public final ModConfigSpec.EnumValue<DropMode> dropMode;

    public static LiteminerConfig create() {
        return new LiteminerConfig(new ModConfigSpec.Builder());
    }

    public LiteminerConfig(ModConfigSpec.Builder builder) {
        preventToolBreaking = builder.translation("liteminer.config.prevent_tool_breaking")
                .comment(":)")
                .define("prevent_tool_breaking", true);
        requireCorrectToolEnabled = builder.translation("liteminer.config.require_correct_tool_enabled")
                .comment(":)")
                .define("require_correct_tool_enabled", false);

        blockBreakLimit = builder.translation("liteminer.config.block_break_limit")
                .comment(":)")
                .defineInRange("block_break_limit", 64, 1, 2048);

        harvestTimePerBlockModifierEnabled =
                builder.translation("liteminer.config.harvest_time_per_block_modifier_enabled")
                        .comment(":)")
                        .define("harvest_time_per_block_modifier_enabled", false);
        harvestTimePerBlockModifier = builder.translation("liteminer.config.harvest_time_per_block_modifier")
                .comment(":)")
                .defineInRange("harvest_time_per_block_modifier", 2d, 1.0d, 10d);

        foodExhaustionEnabled = builder.translation("liteminer.config.food_exhaustion_enabled")
                .comment(":)")
                .define("food_exhaustion_enabled", true);
        foodExhaustion = builder.translation("liteminer.config.food_exhaustion")
                .comment(":)")
                .defineInRange("food_exhaustion", 0.2d, 0.0d, 1d);
        allowVeinMiningAtZeroHunger = builder.translation("liteminer.config.allow_vein_mining_at_zero_hunger")
                .comment("Allows vein mining when the player's food level is zero.")
                .define("allow_vein_mining_at_zero_hunger", true);

        distinguishGrownCrops = builder.translation("liteminer.config.distinguish_grown_crops")
                .comment(":)")
                .define("distinguish_grown_crops", true);

        matchDeepslateOreVariants = builder.translation("liteminer.config.match_deepslate_ore_variants")
                .comment(":)")
                .define("match_deepslate_ore_variants", true);

        dropMode = builder.translation("liteminer.config.drop_mode")
                .comment("Where the items and experience of every block after the first one land.")
                .defineEnum("drop_mode", DropMode.TOGETHER);

        spec = builder.build();
    }

    public DropMode dropMode() {
        return dropMode.get();
    }
}
