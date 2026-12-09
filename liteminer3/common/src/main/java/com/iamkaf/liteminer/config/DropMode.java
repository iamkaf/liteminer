package com.iamkaf.liteminer.config;

import net.minecraft.network.chat.Component;
import net.neoforged.neoforge.common.TranslatableEnum;

import java.util.Locale;

/** Where the items and experience of every block after the first one land. Names itself in the config screen. */
public enum DropMode implements TranslatableEnum {
    TOGETHER,
    EACH_BLOCK;

    public String translationKey() {
        return "liteminer.config.drop_mode." + name().toLowerCase(Locale.ROOT);
    }

    @Override
    public Component getTranslatedName() {
        return Component.translatable(translationKey());
    }
}
