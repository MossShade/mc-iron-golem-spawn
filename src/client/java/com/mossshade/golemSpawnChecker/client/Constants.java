package com.mossshade.golemSpawnChecker.client;

import net.minecraft.client.option.KeyBinding;
import net.minecraft.util.Identifier;

public class Constants {
    private Constants() {}

    public static final String CONFIG_PATH = "config/golemspawnchecker.json";

    public static final String KEYBINDING = "key";

    public static final KeyBinding.Category CATEGORY = KeyBinding.Category.create(Identifier.of("golemspawnchecker", "golemspawnchecker"));
    public static final String SCAN_KEY = "key.golemspawnchecker.scan";
    public static final String CLEAR_KEY = "key.golemspawnchecker.clear";
    public static final String CALCULATE_HITBOX = "cycling-button.golemspawnchecker.hitbox";

    public static final String DONE_BUTTON = "gui.done";

}
