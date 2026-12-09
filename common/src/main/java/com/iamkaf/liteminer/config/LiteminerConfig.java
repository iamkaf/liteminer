package com.iamkaf.liteminer.config;

import com.iamkaf.konfig.api.v1.ConfigBuilder;
import com.iamkaf.konfig.api.v1.ConfigScope;
import com.iamkaf.konfig.api.v1.ConfigValue;
import com.iamkaf.konfig.api.v1.Konfig;
import com.iamkaf.konfig.api.v1.SyncMode;
import com.iamkaf.liteminer.Constants;

/**
 * Common settings, stored with Konfig. Lines that still ship Liteminer 3 replace this class with the Forge Config API
 * Port one in {@code liteminer3/}.
 */
public final class LiteminerConfig {
    public final ConfigValue<Boolean> requireCorrectToolEnabled;
    public final ConfigValue<Boolean> preventToolBreaking;
    public final ConfigValue<Integer> blockBreakLimit;
    public final ConfigValue<Boolean> harvestTimePerBlockModifierEnabled;
    public final ConfigValue<Double> harvestTimePerBlockModifier;
    public final ConfigValue<Boolean> foodExhaustionEnabled;
    public final ConfigValue<Double> foodExhaustion;
    public final ConfigValue<Boolean> allowVeinMiningAtZeroHunger;
    public final ConfigValue<Boolean> distinguishGrownCrops;
    public final ConfigValue<Boolean> matchDeepslateOreVariants;
    public final ConfigValue<String> dropMode;

    /** Builds the common config and registers it with Konfig. */
    public static LiteminerConfig create() {
        ConfigBuilder builder = Konfig.builder(Constants.MOD_ID, "common")
                .scope(ConfigScope.COMMON)
                .syncMode(SyncMode.LOGIN_AND_RELOAD)
                .fileName("liteminer-common.toml")
                .schemaVersion(1)
                .migrate(0, context -> {
                    context.rename("prevent_tool_breaking", "safety.prevent_tool_breaking");
                    context.rename("require_correct_tool_enabled", "safety.require_correct_tool_enabled");
                    context.rename("block_break_limit", "limits.block_break_limit");
                    context.rename("harvest_time_per_block_modifier_enabled", "harvest.harvest_time_per_block_modifier_enabled");
                    context.rename("harvest_time_per_block_modifier", "harvest.harvest_time_per_block_modifier");
                    context.rename("food_exhaustion_enabled", "harvest.food_exhaustion_enabled");
                    context.rename("food_exhaustion", "harvest.food_exhaustion");
                    context.rename("distinguish_grown_crops", "matching.distinguish_grown_crops");
                    context.rename("match_deepslate_ore_variants", "matching.match_deepslate_ore_variants");
                })
                .comment("Common Liteminer settings synced from the server when multiplayer policy requires it.")
                .info(info -> info
                        .headerKey("liteminer.config.info.common.header")
                        .inlineTextKey("liteminer.config.info.common.text")
                        .urlKey("liteminer.config.info.report_issue", "https://github.com/iamkaf/liteminer"));
        LiteminerConfig config = new LiteminerConfig(builder);
        builder.build();
        return config;
    }

    private LiteminerConfig(ConfigBuilder builder) {
        builder.push("safety")
                .categoryComment("Safety checks that prevent vein mining from doing something destructive or unintended.")
                .categoryInfo(info -> info
                        .headerKey("liteminer.config.info.safety.header")
                        .inlineTextKey("liteminer.config.info.safety.text"))
                .header("Safety");
        preventToolBreaking = builder.bool("prevent_tool_breaking", true)
                .comment("Stops vein mining before the active tool breaks.")
                .info(info -> info.inlineTextKey("liteminer.config.prevent_tool_breaking.info"))
                .sync(true)
                .build();
        requireCorrectToolEnabled = builder.bool("require_correct_tool_enabled", false)
                .comment("Requires the held tool to be appropriate for every block in the vein.")
                .info(info -> info.inlineTextKey("liteminer.config.require_correct_tool_enabled.info"))
                .sync(true)
                .build();
        builder.pop();

        builder.push("limits")
                .categoryComment("Hard limits for a single vein mining action.")
                .categoryInfo(info -> info
                        .headerKey("liteminer.config.info.limits.header")
                        .inlineTextKey("liteminer.config.info.limits.text"))
                .header("Limits");
        blockBreakLimit = builder.intRange("block_break_limit", 64, 1, 2048)
                .comment("Maximum number of blocks that can be broken by one vein mining action.")
                .info(info -> info.inlineTextKey("liteminer.config.block_break_limit.info"))
                .sync(true)
                .build();
        builder.pop();

        builder.push("drops")
                .categoryComment("Where vein mining places items and experience.")
                .categoryInfo(info -> info
                        .headerKey("liteminer.config.info.drops.header")
                        .inlineTextKey("liteminer.config.info.drops.text"))
                .header("Drops");
        dropMode = builder.dropdown("drop_mode", DropMode.TOGETHER.name(), options -> options
                        .option(DropMode.TOGETHER.name(), option -> option.labelKey(DropMode.TOGETHER.translationKey()))
                        .option(DropMode.EACH_BLOCK.name(), option -> option.labelKey(DropMode.EACH_BLOCK.translationKey())))
                .comment("Where the items and experience of every block after the first one land.")
                .info(info -> info.inlineTextKey("liteminer.config.drop_mode.info"))
                .sync(true)
                .build();
        builder.pop();

        builder.push("harvest")
                .categoryComment("Gameplay costs applied while vein mining.")
                .categoryInfo(info -> info
                        .headerKey("liteminer.config.info.harvest.header")
                        .inlineTextKey("liteminer.config.info.harvest.text"))
                .header("Harvest Cost");
        harvestTimePerBlockModifierEnabled =
                builder.bool("harvest_time_per_block_modifier_enabled", false)
                        .comment("Enables additional mining time based on how many blocks are selected.")
                        .info(info -> info.inlineTextKey("liteminer.config.harvest_time_per_block_modifier_enabled.info"))
                        .sync(true)
                        .build();
        harvestTimePerBlockModifier = builder.doubleRange("harvest_time_per_block_modifier", 2d, 1.0d, 10d)
                .comment("Multiplier used when scaling mining time for larger vein mining selections.")
                .info(info -> info.inlineTextKey("liteminer.config.harvest_time_per_block_modifier.info"))
                .sync(true)
                .build();

        foodExhaustionEnabled = builder.bool("food_exhaustion_enabled", true)
                .comment("Enables hunger exhaustion per block mined by vein mining.")
                .info(info -> info.inlineTextKey("liteminer.config.food_exhaustion_enabled.info"))
                .sync(true)
                .build();
        foodExhaustion = builder.doubleRange("food_exhaustion", 0.2d, 0.0d, 1d)
                .comment("Food exhaustion applied for each block broken by vein mining.")
                .info(info -> info.inlineTextKey("liteminer.config.food_exhaustion.info"))
                .sync(true)
                .build();
        allowVeinMiningAtZeroHunger = builder.bool("allow_vein_mining_at_zero_hunger", true)
                .comment("Allows vein mining when the player's food level is zero.")
                .info(info -> info.inlineTextKey("liteminer.config.allow_vein_mining_at_zero_hunger.info"))
                .sync(true)
                .build();
        builder.pop();

        builder.push("matching")
                .categoryComment("Shapeless vein matching rules. Tunnel, staircase, and 3x3 shapes follow their geometry instead of these family checks.")
                .categoryInfo(info -> info
                        .headerKey("liteminer.config.info.matching.header")
                        .inlineTextKey("liteminer.config.info.matching.text"))
                .header("Block Matching");
        distinguishGrownCrops = builder.bool("distinguish_grown_crops", true)
                .comment("Keeps fully-grown crops and growing crops in separate shapeless vein mining groups.")
                .info(info -> info.inlineTextKey("liteminer.config.distinguish_grown_crops.info"))
                .sync(true)
                .build();

        matchDeepslateOreVariants = builder.bool("match_deepslate_ore_variants", true)
                .comment("Treats regular and deepslate variants of the same ore as matching blocks during shapeless vein mining.")
                .info(info -> info.inlineTextKey("liteminer.config.match_deepslate_ore_variants.info"))
                .sync(true)
                .build();
        builder.pop();
    }

    public DropMode dropMode() {
        return DropMode.valueOf(dropMode.get());
    }
}
