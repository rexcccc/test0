package com.indominrex.monomod.theme;

public enum ModTheme {
    MONOCHROME("MONOMOD", "#0A0A0A", "#1A1A1A", "#FFFFFF", "#F0F0F0"),
    STARMOD("STARMOD", "#030308", "#0D0D14", "#D9D9E3", "#FFFFFF"),
    TIKOMOD("TIKOMOD", "#041224", "#0A2647", "#48CAE4", "#CAF0F8");

    public final String brandTitle;
    public final String backgroundHex;
    public final String subPanelHex;
    public final String borderHex;
    public final String textHex;

    ModTheme(String brandTitle, String backgroundHex, String subPanelHex, String borderHex, String textHex) {
        this.brandTitle = brandTitle;
        this.backgroundHex = backgroundHex;
        this.subPanelHex = subPanelHex;
        this.borderHex = borderHex;
        this.textHex = textHex;
    }
}
