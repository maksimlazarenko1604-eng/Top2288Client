package com.top228.client;

import java.util.LinkedHashMap;
import java.util.Map;

public final class ModuleManager {
    private final Map<String, Boolean> states = new LinkedHashMap<>();
    private String accent = "#ED89D9";

    public ModuleManager() {
        String[] names = {"KillAura", "Hitboxes", "Reach", "AutoClicker", "SmoothAim", "Sprint", "Speed", "Step", "Spider", "Fly", "LongJump", "Jesus", "HUD", "ClientColor", "Fullbright", "ESP", "Trails", "ChinaHat", "NoFall", "Velocity", "FastConsume", "AutoArmor", "Tower", "ChestStealer", "Timer", "FastBreak"};
        for (String name : names) states.put(name, false);
    }
    public boolean enabled(String name) { return states.getOrDefault(name, false); }
    public void toggle(String name) { states.computeIfPresent(name, (k, v) -> !v); }
    public Map<String, Boolean> all() { return states; }
    public String accent() { return accent; }
    public void accent(String value) { accent = value; }
}
