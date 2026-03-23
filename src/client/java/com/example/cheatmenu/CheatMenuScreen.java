package com.example.cheatmenu;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class CheatMenuScreen extends Screen {

    private EditBox reachField;
    private EditBox damageField;
    private EditBox dupField;

    public CheatMenuScreen() {
        super(Component.literal("Cheat Menu"));
    }

    @Override
    protected void init() {
        int centerX = this.width / 2;
        int startY = 20;
        int bw = 160; // button width
        int bh = 20;  // button height
        int gap = 24;
        int col1 = centerX - 170;
        int col2 = centerX + 10;

        // --- Column 1 ---
        addToggleButton(col1, startY,           bw, bh, "Flight",        CheatState.flightEnabled,        v -> CheatState.flightEnabled = v);
        addToggleButton(col1, startY + gap,     bw, bh, "Invincibility", CheatState.invincibilityEnabled, v -> CheatState.invincibilityEnabled = v);
        addToggleButton(col1, startY + gap * 2, bw, bh, "Freecam",       CheatState.freecamEnabled,       v -> CheatState.freecamEnabled = v);
        addToggleButton(col1, startY + gap * 3, bw, bh, "Freelook (F5)", CheatState.freelookEnabled,      v -> CheatState.freelookEnabled = v);
        addToggleButton(col1, startY + gap * 4, bw, bh, "Jesus (Water)", CheatState.jesusEnabled,         v -> CheatState.jesusEnabled = v);

        // --- Column 2 ---
        addToggleButton(col2, startY,           bw, bh, "No Fall Damage", CheatState.noFallEnabled,      v -> CheatState.noFallEnabled = v);
        addToggleButton(col2, startY + gap,     bw, bh, "Player ESP",     CheatState.playerEspEnabled,   v -> CheatState.playerEspEnabled = v);
        addToggleButton(col2, startY + gap * 2, bw, bh, "Chest ESP",      CheatState.chestEspEnabled,    v -> CheatState.chestEspEnabled = v);
        addToggleButton(col2, startY + gap * 3, bw, bh, "Extra Damage",   CheatState.extraDamageEnabled, v -> CheatState.extraDamageEnabled = v);
        addToggleButton(col2, startY + gap * 4, bw, bh, "Custom Reach",   CheatState.reachEnabled,       v -> CheatState.reachEnabled = v);

        // --- Customizable fields ---
        int fieldY = startY + gap * 6;

        // Reach
        this.addRenderableWidget(Button.builder(Component.literal("Set Reach"), b -> applyReach())
                .bounds(col1, fieldY, 70, bh).build());
        reachField = new EditBox(this.font, col1 + 75, fieldY, 85, bh, Component.literal("Reach"));
        reachField.setValue(String.valueOf(CheatState.reachDistance));
        this.addRenderableWidget(reachField);

        // Extra Damage
        this.addRenderableWidget(Button.builder(Component.literal("Set Damage Mult"), b -> applyDamage())
                .bounds(col2, fieldY, 100, bh).build());
        damageField = new EditBox(this.font, col2 + 105, fieldY, 65, bh, Component.literal("Damage"));
        damageField.setValue(String.valueOf(CheatState.extraDamageMultiplier));
        this.addRenderableWidget(damageField);

        // Item Duplicator
        int dupY = fieldY + gap;
        this.addRenderableWidget(Button.builder(Component.literal("Duplicate Item"), b -> duplicateItem())
                .bounds(col1, dupY, 100, bh).build());
        dupField = new EditBox(this.font, col1 + 105, dupY, 60, bh, Component.literal("Amount"));
        dupField.setValue(String.valueOf(CheatState.dupAmount));
        this.addRenderableWidget(dupField);

        // Close
        this.addRenderableWidget(Button.builder(Component.literal("Close"), b -> this.onClose())
                .bounds(centerX - 50, this.height - 30, 100, bh).build());
    }

    private void addToggleButton(int x, int y, int w, int h, String label, boolean currentState, java.util.function.Consumer<Boolean> setter) {
        final boolean[] state = {currentState};
        this.addRenderableWidget(Button.builder(
                Component.literal(label + ": " + (state[0] ? "§aON" : "§cOFF")),
                b -> {
                    state[0] = !state[0];
                    setter.accept(state[0]);
                    b.setMessage(Component.literal(label + ": " + (state[0] ? "§aON" : "§cOFF")));
                }
        ).bounds(x, y, w, h).build());
    }

    private void applyReach() {
        try {
            CheatState.reachDistance = Float.parseFloat(reachField.getValue());
        } catch (NumberFormatException ignored) {}
    }

    private void applyDamage() {
        try {
            CheatState.extraDamageMultiplier = Float.parseFloat(damageField.getValue());
        } catch (NumberFormatException ignored) {}
    }

    private void duplicateItem() {
        try {
            CheatState.dupAmount = Integer.parseInt(dupField.getValue());
        } catch (NumberFormatException ignored) {}
        if (minecraft != null && minecraft.player != null) {
            var item = minecraft.player.getMainHandItem();
            if (!item.isEmpty()) {
                var copy = item.copy();
                copy.setCount(Math.min(CheatState.dupAmount, copy.getMaxStackSize()));
                minecraft.player.getInventory().add(copy);
            }
        }
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        this.renderBackground(graphics, mouseX, mouseY, delta);
        graphics.drawCenteredString(this.font, "§6§lCheat Menu", this.width / 2, 6, 0xFFFFFF);
        super.render(graphics, mouseX, mouseY, delta);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
