/*
Dosya Yolu: REPO_ROOT/src/test/java/com/jexporter/config/UiThemeTest.java
Amac: Uc onayli palet ve Swing token uygulamasini test etmek
Modul - Test Java
Version: 2.5.0
Aciklama: Exact primary/on-primary/background pins and invalid fallback
Bagimli Oldugu Katman: Test | View
*/
package com.jexporter.config;

import java.awt.Color;
import javax.swing.UIManager;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class UiThemeTest {
    @Test void exactPalettesAndDefaults() {
        assertSame(UiTheme.resolve("light"), UiTheme.resolve(null));
        assertSame(UiTheme.resolve("light"), UiTheme.resolve("invalid"));
        assertEquals(new Color(0xF5F5F7), UiTheme.resolve("light").background());
        assertEquals(new Color(0x005DB8), UiTheme.resolve("light").primary());
        UiTheme.install("dark");
        assertEquals(new Color(0x202020), UiTheme.current().background());
        assertEquals(new Color(0x8EC5FF), UiTheme.current().primary());
        assertEquals(new Color(0x101B2A), UIManager.getColor("List.selectionForeground"));
        UiTheme.install("turkuaz");
        assertEquals(new Color(0xE9FBF9), UiTheme.current().background());
        assertEquals(new Color(0x0F766E), UiTheme.current().primary());
        assertEquals(new Color(0xFFFFFF), UIManager.getColor("ComboBox.selectionForeground"));
        UiTheme.install("light");
        assertEquals(new Color(0x0055A5), UIManager.getColor("Button.focus"));
    }
}
