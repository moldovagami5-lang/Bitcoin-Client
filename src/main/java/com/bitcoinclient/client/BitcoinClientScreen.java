
package com.bitcoinclient.client;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class BitcoinClientScreen extends Screen {

    private boolean storageESP = false;
    private boolean blockESP = false;

    public BitcoinClientScreen() {
        super(Text.literal("Bitcoin Client"));
    }

    @Override
    protected void init() {
        int centerX = this.width / 2;
        int centerY = this.height / 2;

        addDrawableChild(ButtonWidget.builder(
                Text.literal("Storage ESP: OFF"),
                button -> {
                    storageESP = !storageESP;
                    button.setMessage(Text.literal(
                            "Storage ESP: " + (storageESP ? "ON" : "OFF")
                    ));
                }
        ).dimensions(centerX - 100, centerY - 20, 200, 20).build());

        addDrawableChild(ButtonWidget.builder(
                Text.literal("Block ESP: OFF"),
                button -> {
                    blockESP = !blockESP;
                    button.setMessage(Text.literal(
                            "Block ESP: " + (blockESP ? "ON" : "OFF")
                    ));
                }
        ).dimensions(centerX - 100, centerY + 10, 200, 20).build());
    }

    @Override
    public void render(DrawContext context, int mouseX,
                       int mouseY, float delta) {

        renderBackground(context, mouseX, mouseY, delta);

        int centerX = this.width / 2;
        int centerY = this.height / 2;

        context.fill(
                centerX - 125, centerY - 100,
                centerX + 125, centerY + 100,
                0xFF111111
        );

        context.drawCenteredTextWithShadow(
                textRenderer,
                Text.literal("BITCOIN CLIENT"),
                centerX, centerY - 75,
                0xFFFFD700
        );

        super.render(context, mouseX, mouseY, delta);
    }
}
