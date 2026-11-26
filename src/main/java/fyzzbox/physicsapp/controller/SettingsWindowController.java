package fyzzbox.physicsapp.controller;

import fyzzbox.physicsapp.app.AppPreferences;
import fyzzbox.physicsapp.app.SceneManager;
import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.stage.Stage;

public class SettingsWindowController {
    @FXML private ComboBox<String> themeSelector;
    @FXML private CheckBox showTooltips;

    private SceneManager sceneManager;
    private Stage settingsStage;
    private String initialTheme;
    private boolean initialShowTooltips;
    private boolean saved;

    public void setSceneManager(SceneManager sceneManager) {
        this.sceneManager = sceneManager;
        AppPreferences preferences = sceneManager.getAppPreferences();
        initialTheme = preferences.getTheme();
        initialShowTooltips = preferences.isShowTooltips();
        themeSelector.setValue(initialTheme);
        showTooltips.setSelected(initialShowTooltips);
    }

    public void setSettingsStage(Stage settingsStage) {
        this.settingsStage = settingsStage;
        settingsStage.setOnHidden(event -> restorePreferencesUnlessSaved());
    }

    public void update() {
    }

    public void onSettingChanged(String key, Object val) {
    }

    @FXML
    private void onApplyClicked() {
        applyPreferences();
    }

    @FXML
    private void onSaveClicked() {
        applyPreferences();
        sceneManager.getAppPreferences().save();
        saved = true;
        closeWindow();
    }

    @FXML private void onCancelClicked() { closeWindow(); }

    private void applyPreferences() {
        AppPreferences preferences = sceneManager.getAppPreferences();
        preferences.setTheme(themeSelector.getValue());
        preferences.setShowTooltips(showTooltips.isSelected());
        sceneManager.applyThemeToOpenWindows();
    }

    private void restorePreferencesUnlessSaved() {
        if (!saved) {
            AppPreferences preferences = sceneManager.getAppPreferences();
            preferences.setTheme(initialTheme);
            preferences.setShowTooltips(initialShowTooltips);
            sceneManager.applyThemeToOpenWindows();
        }
    }

    private void closeWindow() {
        if (settingsStage != null) {
            settingsStage.close();
        }
    }
}
