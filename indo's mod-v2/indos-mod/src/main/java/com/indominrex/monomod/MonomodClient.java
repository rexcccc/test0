package com.indominrex.monomod;

import com.indominrex.monomod.alerts.PaymentAlertManager;
import com.indominrex.monomod.config.ModConfig;
import com.indominrex.monomod.gui.IndosModScreen;
import com.indominrex.monomod.hud.HudOverlayManager;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class MonomodClient implements ClientModInitializer {
    public static final String MOD_ID = "indos_mod";
    public static ModConfig CONFIG = new ModConfig();
    public static PaymentAlertManager ALERTS = new PaymentAlertManager(CONFIG);
    public static HudOverlayManager HUD = new HudOverlayManager(CONFIG);

    private static KeyBinding openMenuKey;

    @Override
    public void onInitializeClient() {
        openMenuKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.monomod.open_menu",
            InputUtil.Type.KEYSYM,
            GLFW.GLFW_KEY_RIGHT_SHIFT,
            "category.monomod.keys"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openMenuKey.wasPressed()) {
                client.setScreen(new IndosModScreen());
            }
        });

        System.out.println("Initialized Indo's Mod (" + CONFIG.activeTheme.brandTitle + ") // indominrex");
    }
}
