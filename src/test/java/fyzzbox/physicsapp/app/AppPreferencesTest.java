package fyzzbox.physicsapp.app;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AppPreferencesTest {
    @TempDir
    Path temporaryDirectory;

    @Test
    void missingFile_usesDefaultPreferences() {
        AppPreferences preferences = new AppPreferences(preferencesFile());

        assertEquals(AppPreferences.DEFAULT_THEME, preferences.getTheme());
        assertTrue(preferences.isShowTooltips());
    }

    @Test
    void savedPreferences_areLoadedByANewInstance() {
        Path file = preferencesFile();
        AppPreferences preferences = new AppPreferences(file);
        preferences.setTheme("Light");
        preferences.setShowTooltips(false);
        preferences.save();

        AppPreferences reloadedPreferences = new AppPreferences(file);

        assertEquals("Light", reloadedPreferences.getTheme());
        assertFalse(reloadedPreferences.isShowTooltips());
    }

    @Test
    void setTheme_rejectsUnsupportedValues() {
        AppPreferences preferences = new AppPreferences(preferencesFile());

        assertThrows(IllegalArgumentException.class, () -> preferences.setTheme("Sepia"));
    }

    private Path preferencesFile() {
        return temporaryDirectory.resolve("preferences.properties");
    }
}
