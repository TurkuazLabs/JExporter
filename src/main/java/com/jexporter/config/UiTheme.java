/*
Dosya Yolu: REPO_ROOT/src/main/java/com/jexporter/config/UiTheme.java
Amac: Uc onayli tema paletini MainUI ve SplashScreen icin sunmak
Modul - Config Java
Version: 2.5.0
Aciklama: DevStandards 3.6.1 palette candidate 2afad1d1d34ce7cd88443aeee9f608d53dad33c0; no dependency or processing changes
Bagimli Oldugu Katman: Config | View
*/
package com.jexporter.config;

import java.awt.Color;
import java.util.Locale;
import javax.swing.UIManager;
import javax.swing.plaf.ColorUIResource;

public final class UiTheme {
    public record Palette(Color background, Color surface, Color surfaceMuted, Color text, Color textMuted, Color primary, Color onPrimary, Color accent, Color border, Color focus) {}
    private static final Palette LIGHT = new Palette(new Color(0xF5F5F7), new Color(0xFFFFFF), new Color(0xECECEF), new Color(0x1D1D1F), new Color(0x5B5B60), new Color(0x005DB8), new Color(0xFFFFFF), new Color(0x0A84FF), new Color(0x787880), new Color(0x0055A5));
    private static final Palette DARK = new Palette(new Color(0x202020), new Color(0x2B2B2B), new Color(0x383838), new Color(0xF5F5F5), new Color(0xC8C8C8), new Color(0x8EC5FF), new Color(0x101B2A), new Color(0x60CDFF), new Color(0x8C8C8C), new Color(0x9BCBFF));
    private static final Palette TURKUAZ = new Palette(new Color(0xE9FBF9), new Color(0xFFFFFF), new Color(0xCCFBF1), new Color(0x115E59), new Color(0x475569), new Color(0x0F766E), new Color(0xFFFFFF), new Color(0x0D9488), new Color(0x0F766E), new Color(0x115E59));
    private static Palette current = LIGHT;

    private UiTheme() {}
    public static Palette current() { return current; }

    public static Palette resolve(String mode) {
        return switch (mode == null ? "" : mode.trim().toLowerCase(Locale.ROOT)) {
            case "dark" -> DARK;
            case "turkuaz" -> TURKUAZ;
            default -> LIGHT;
        };
    }

    public static void install(String mode) {
        current = resolve(mode);
        for (String key : new String[]{"Panel", "OptionPane", "RootPane", "Viewport", "ScrollPane",
                "Button", "TextField", "ComboBox", "List", "FileChooser", "ToolTip", "ProgressBar"}) {
            put(key + ".background", current.surface());
            put(key + ".foreground", current.text());
        }
        put("Label.foreground", current.text());
        put("ComboBox.selectionBackground", current.primary());
        put("ComboBox.selectionForeground", current.onPrimary());
        put("List.selectionBackground", current.primary());
        put("List.selectionForeground", current.onPrimary());
        put("TextField.selectionBackground", current.primary());
        put("TextField.selectionForeground", current.onPrimary());
        put("Button.focus", current.focus());
        put("ProgressBar.foreground", current.accent());
        put("TextField.caretForeground", current.text());
    }

    private static void put(String key, Color color) {
        UIManager.put(key, new ColorUIResource(color));
    }
}
