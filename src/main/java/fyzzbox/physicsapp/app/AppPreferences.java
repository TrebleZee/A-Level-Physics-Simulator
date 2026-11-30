package fyzzbox.physicsapp.app;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.NoSuchFileException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Objects;
import java.util.Properties;

public final class AppPreferences {
    public static final String DEFAULT_THEME = "Dark";
    public static final boolean DEFAULT_SHOW_TOOLTIPS = true;

    private static final String THEME_KEY = "theme";
    private static final String SHOW_TOOLTIPS_KEY = "showTooltips";
    private static final String LIGHT_THEME = "Light";

    private final Path preferencesFile;
    private String theme = DEFAULT_THEME;
    private boolean showTooltips = DEFAULT_SHOW_TOOLTIPS;

    public AppPreferences() {
        this(Path.of(System.getProperty("user.home"), ".fyzzbox", "preferences.properties"));
    }

    public AppPreferences(Path preferencesFile) {
        this.preferencesFile = Objects.requireNonNull(preferencesFile);
        load();
    }

    public String getTheme() {
        return theme;
    }

    public void setTheme(String theme) {
        if (!DEFAULT_THEME.equals(theme) && !LIGHT_THEME.equals(theme)) {
            throw new IllegalArgumentException("Theme must be Dark or Light");
        }
        this.theme = theme;
    }

    public boolean isShowTooltips() {
        return showTooltips;
    }

    public void setShowTooltips(boolean showTooltips) {
        this.showTooltips = showTooltips;
    }

    public void save() {
        Properties properties = new Properties();
        properties.setProperty(THEME_KEY, theme);
        properties.setProperty(SHOW_TOOLTIPS_KEY, Boolean.toString(showTooltips));

        try {
            Path absoluteFile = preferencesFile.toAbsolutePath();
            Files.createDirectories(absoluteFile.getParent());
            try (OutputStream output = Files.newOutputStream(absoluteFile)) {
                properties.store(output, "FyzzBox application preferences");
            }
        } catch (IOException exception) {
            throw new IllegalStateException("Could not save application preferences", exception);
        }
    }

    private void load() {
        Properties properties = new Properties();
        try (InputStream input = Files.newInputStream(preferencesFile)) {
            properties.load(input);
        } catch (NoSuchFileException ignored) {
            return;
        } catch (IOException exception) {
            throw new IllegalStateException("Could not load application preferences", exception);
        }

        setTheme(properties.getProperty(THEME_KEY, DEFAULT_THEME));
        String showTooltipsValue = properties.getProperty(
                SHOW_TOOLTIPS_KEY, Boolean.toString(DEFAULT_SHOW_TOOLTIPS));
        if (!"true".equalsIgnoreCase(showTooltipsValue)
                && !"false".equalsIgnoreCase(showTooltipsValue)) {
            throw new IllegalStateException("Invalid Show Tooltips preference");
        }
        showTooltips = Boolean.parseBoolean(showTooltipsValue);
    }
}
