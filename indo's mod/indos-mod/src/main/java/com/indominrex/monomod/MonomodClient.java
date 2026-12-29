package com.indominrex.monomod;

import com.indominrex.monomod.alerts.PaymentAlertManager;
import com.indominrex.monomod.config.ModConfig;
import com.indominrex.monomod.hud.HudOverlayManager;
import net.fabricmc.api.ClientModInitializer;

public class MonomodClient implements ClientModInitializer {
    public static final String MOD_ID = "indos_mod";
    public static ModConfig CONFIG = new ModConfig();
    public static PaymentAlertManager ALERTS = new PaymentAlertManager(CONFIG);
    public static HudOverlayManager HUD = new HudOverlayManager(CONFIG);

    @Override
    public void onInitializeClient() {
        System.out.println("Initialized Indo's Mod (" + CONFIG.activeTheme.brandTitle + ") // indominrex");
    }
}
