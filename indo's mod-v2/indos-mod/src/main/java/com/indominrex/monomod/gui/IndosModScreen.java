package com.indominrex.monomod.gui;

import com.indominrex.monomod.MonomodClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public class IndosModScreen extends Screen {
    public IndosModScreen() {
        super(Text.literal("Indo's Mod"));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);
        context.drawCenteredTextWithShadow(
            this.textRenderer,
            Text.literal(MonomodClient.CONFIG.activeTheme.brandTitle + " // indominrex"),
            this.width / 2,
            this.height / 2 - 20,
            0x48CAE4
        );
    }
}
