package com.top228.client;

import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

import java.util.List;
import java.util.Map;

public final class ClickGuiScreen extends Screen {
    private static final int PINK = 0xFFED89D9;
    private static final int PANEL = 0xE91A1720;
    private static final int ROW = 0xB52B2632;
    private static final List<Category> CATEGORIES = List.of(
            new Category("Combat", List.of("KillAura", "Hitboxes", "Reach", "AutoClicker", "SmoothAim")),
            new Category("Movement", List.of("Sprint", "Speed", "Step", "Spider", "Fly", "LongJump", "Jesus")),
            new Category("Render", List.of("HUD", "ClientColor", "Fullbright", "ESP", "Trails", "ChinaHat")),
            new Category("Player", List.of("NoFall", "Velocity", "FastConsume", "AutoArmor")),
            new Category("World", List.of("Tower", "ChestStealer", "Timer", "FastBreak"))
    );
    private String search = "";
    private int scroll = 0;

    public ClickGuiScreen() { super(Text.literal("Top228 Client")); }
    @Override public boolean shouldPause() { return false; }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        int totalW = Math.min(width - 28, 970);
        int x0 = (width - totalW) / 2;
        int top = Math.max(28, (height - 420) / 2);
        ctx.fill(x0 - 8, top - 28, x0 + totalW + 8, top + 430, 0xB90A090D);
        ctx.drawText(textRenderer, "TOP228", x0, top - 20, PINK, false);
        ctx.drawText(textRenderer, "CLIENT  /  1.21.11", x0 + 74, top - 20, 0xFFB7AEBB, false);
        int gap = 9;
        int colW = (totalW - gap * 4) / 5;
        for (int c = 0; c < CATEGORIES.size(); c++) {
            Category category = CATEGORIES.get(c);
            int x = x0 + c * (colW + gap);
            ctx.fill(x, top, x + colW, top + 382, PANEL);
            ctx.fill(x, top, x + colW, top + 2, PINK);
            ctx.drawText(textRenderer, category.name, x + 12, top + 12, 0xFFFFFFFF, false);
            int y = top + 38 - scroll;
            for (String module : category.modules) {
                if (!search.isBlank() && !module.toLowerCase().contains(search.toLowerCase())) continue;
                if (y > top + 350 || y < top - 18) { y += 31; continue; }
                boolean on = Top228Client.MODULES.enabled(module);
                int bg = on ? 0xCC583D58 : ROW;
                ctx.fill(x + 7, y - 4, x + colW - 7, y + 22, bg);
                if (on) ctx.fill(x + 7, y - 4, x + 10, y + 22, PINK);
                ctx.drawText(textRenderer, module, x + 16, y + 3, on ? PINK : 0xFFE7E1EA, false);
                ctx.drawText(textRenderer, on ? "ON" : "OFF", x + colW - 39, y + 3, on ? PINK : 0xFF938B98, false);
                y += 31;
            }
        }
        ctx.fill(x0, top + 394, x0 + totalW, top + 424, PANEL);
        ctx.drawText(textRenderer, "SEARCH: " + (search.isEmpty() ? "type to filter modules" : search), x0 + 12, top + 404, 0xFFE9E2EB, false);
        ctx.drawText(textRenderer, "RIGHT SHIFT  •  CLOSE", x0 + totalW - 164, top + 404, PINK, false);
        super.render(ctx, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        if (click.button() != 0) return super.mouseClicked(click, doubled);
        double mouseX = click.x(), mouseY = click.y();
        int totalW = Math.min(width - 28, 970), x0 = (width - totalW) / 2;
        int top = Math.max(28, (height - 420) / 2), gap = 9, colW = (totalW - gap * 4) / 5;
        for (int c = 0; c < CATEGORIES.size(); c++) {
            Category category = CATEGORIES.get(c); int x = x0 + c * (colW + gap); int y = top + 38 - scroll;
            for (String module : category.modules) {
                if (!search.isBlank() && !module.toLowerCase().contains(search.toLowerCase())) continue;
                if (mouseX >= x + 7 && mouseX <= x + colW - 7 && mouseY >= y - 4 && mouseY <= y + 22) {
                    Top228Client.MODULES.toggle(module); return true;
                }
                y += 31;
            }
        }
        return super.mouseClicked(click, doubled);
    }

    @Override public boolean charTyped(CharInput input) {
        if (input.isValidChar() && search.length() < 24) { search += input.asString(); return true; }
        return super.charTyped(input);
    }
    @Override public boolean keyPressed(KeyInput input) {
        int keyCode = input.getKeycode();
        if (keyCode == GLFW.GLFW_KEY_BACKSPACE && !search.isEmpty()) { search = search.substring(0, search.length() - 1); return true; }
        if (keyCode == GLFW.GLFW_KEY_ESCAPE || keyCode == GLFW.GLFW_KEY_RIGHT_SHIFT) { close(); return true; }
        if (keyCode == GLFW.GLFW_KEY_DOWN) { scroll = Math.min(140, scroll + 31); return true; }
        if (keyCode == GLFW.GLFW_KEY_UP) { scroll = Math.max(0, scroll - 31); return true; }
        return super.keyPressed(input);
    }
    private record Category(String name, List<String> modules) {}
}
