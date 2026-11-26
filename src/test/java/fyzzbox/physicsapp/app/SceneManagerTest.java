package fyzzbox.physicsapp.app;

import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ListView;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.stage.Stage;
import javafx.stage.Window;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SceneManagerTest {
    @TempDir
    Path temporaryDirectory;

    private Stage stage;
    private SceneManager sceneManager;

    @BeforeAll
    static void startJavaFxToolkit() throws InterruptedException {
        FxTestSupport.startToolkit();
    }

    @AfterAll
    static void stopJavaFxToolkit() {
        FxTestSupport.stopToolkit();
    }

    @BeforeEach
    void createStage() throws Exception {
        FxTestSupport.onFxThread(() -> {
            stage = new Stage();
            sceneManager = new SceneManager(
                    stage, new AppPreferences(temporaryDirectory.resolve("preferences.properties")));
            return null;
        });
    }

    @AfterEach
    void closeStage() throws Exception {
        FxTestSupport.onFxThread(() -> {
            if (stage != null) {
                stage.close();
            }
            return null;
        });
    }

    @Test
    void showStartView_loadsStartScreenAtDefaultSize() throws Exception {
        FxTestSupport.onFxThread(() -> {
            sceneManager.showStartView();

            assertEquals("Physics Sim - Start", stage.getTitle());
            assertEquals(1200.0, stage.getScene().getWidth());
            assertEquals(800.0, stage.getScene().getHeight());
            assertNotNull(button(stage, "Start"));
            return null;
        });
    }

    @Test
    void showSimulationView_loadsSimulationScreen() throws Exception {
        FxTestSupport.onFxThread(() -> {
            sceneManager.showSimulationView();

            assertEquals("Physics Sim - Simulation", stage.getTitle());
            assertNotNull(stage.getScene().lookup("#timeScale"));
            return null;
        });
    }

    @Test
    void startNewNavigation_reachesSimulationScreen() throws Exception {
        FxTestSupport.onFxThread(() -> {
            sceneManager.showStartView();
            button(stage, "Start").fire();
            button(stage, "#startNewButton").fire();

            assertEquals("Physics Sim - Simulation", stage.getTitle());
            return null;
        });
    }

    @Test
    void startAndMainMenuNavigation_supportsForwardAndBack() throws Exception {
        FxTestSupport.onFxThread(() -> {
            sceneManager.showStartView();
            button(stage, "Start").fire();

            assertEquals("Physics Sim - Main Menu", stage.getTitle());
            assertNotNull(stage.getScene().lookup("#loadSavedButton"));

            button(stage, "#backButton").fire();

            assertEquals("Physics Sim - Start", stage.getTitle());
            assertNotNull(button(stage, "Start"));
            return null;
        });
    }

    @Test
    void mainMenuActions_openSavedScenariosAndSettings() throws Exception {
        FxTestSupport.onFxThread(() -> {
            sceneManager.showMainMenuView();
            button(stage, "#loadSavedButton").fire();

            assertEquals("Physics Sim - Saved Scenarios", stage.getTitle());

            sceneManager.showMainMenuView();
            button(stage, "#settingsButton").fire();

            Stage settingsStage = settingsWindow();
            assertNotNull(settingsStage);
            assertEquals("Physics Sim - Settings", settingsStage.getTitle());
            settingsStage.close();
            return null;
        });
    }

    @Test
    void savedScenarioNavigation_returnsToMenuAndOpensSelectedScenario() throws Exception {
        FxTestSupport.onFxThread(() -> {
            sceneManager.showMainMenuView();
            button(stage, "#loadSavedButton").fire();
            button(stage, "Back").fire();

            assertEquals("Physics Sim - Main Menu", stage.getTitle());

            button(stage, "#loadSavedButton").fire();
            @SuppressWarnings("unchecked")
            ListView<String> scenarios = (ListView<String>) stage.getScene().lookup("#builtinList");
            assertNotNull(scenarios);
            scenarios.getItems().add("Test scenario");
            scenarios.getSelectionModel().select("Test scenario");
            button(stage, "Open").fire();

            assertEquals("Physics Sim - Simulation", stage.getTitle());
            return null;
        });
    }

    @Test
    void simulationSettingsAndExit_routesToSettingsAndMainMenu() throws Exception {
        FxTestSupport.onFxThread(() -> {
            sceneManager.showSimulationView();
            button(stage, "#settingsButton").fire();

            Stage settingsStage = settingsWindow();
            assertNotNull(settingsStage);
            assertEquals("Physics Sim - Settings", settingsStage.getTitle());
            assertEquals(stage, settingsStage.getOwner());
            settingsStage.close();

            menuItem(stage, "File", "Exit").fire();
            assertEquals("Physics Sim - Main Menu", stage.getTitle());
            return null;
        });
    }

    @Test
    void settingsApply_updatesThemeAndCancelRestoresOpeningPreferences() throws Exception {
        FxTestSupport.onFxThread(() -> {
            sceneManager.showMainMenuView();
            button(stage, "#settingsButton").fire();
            Stage settingsStage = settingsWindow();
            assertNotNull(settingsStage);

            themeSelector(settingsStage).setValue("Light");
            showTooltips(settingsStage).setSelected(false);
            button(settingsStage, "Apply").fire();

            assertEquals("Light", sceneManager.getAppPreferences().getTheme());
            assertFalse(sceneManager.getAppPreferences().isShowTooltips());
            assertStylesheet(stage, "lighttheme.css");
            assertStylesheet(settingsStage, "lighttheme.css");
            assertTrue(settingsStage.isShowing());

            button(settingsStage, "Cancel").fire();

            assertEquals(AppPreferences.DEFAULT_THEME, sceneManager.getAppPreferences().getTheme());
            assertTrue(sceneManager.getAppPreferences().isShowTooltips());
            assertStylesheet(stage, "darktheme.css");
            AppPreferences persistedPreferences = new AppPreferences(
                    temporaryDirectory.resolve("preferences.properties"));
            assertEquals(AppPreferences.DEFAULT_THEME, persistedPreferences.getTheme());
            assertTrue(persistedPreferences.isShowTooltips());
            return null;
        });
    }

    @Test
    void settingsSave_persistsPreferencesAndUsesThemeAcrossViews() throws Exception {
        FxTestSupport.onFxThread(() -> {
            sceneManager.showMainMenuView();
            button(stage, "#settingsButton").fire();
            Stage settingsStage = settingsWindow();
            assertNotNull(settingsStage);

            themeSelector(settingsStage).setValue("Light");
            showTooltips(settingsStage).setSelected(false);
            button(settingsStage, "Save").fire();

            assertFalse(settingsStage.isShowing());
            assertEquals("Light", sceneManager.getAppPreferences().getTheme());
            assertFalse(sceneManager.getAppPreferences().isShowTooltips());
            AppPreferences reloadedPreferences = new AppPreferences(
                    temporaryDirectory.resolve("preferences.properties"));
            assertEquals("Light", reloadedPreferences.getTheme());
            assertFalse(reloadedPreferences.isShowTooltips());

            sceneManager.showStartView();
            assertStylesheet(stage, "lighttheme.css");
            sceneManager.showMainMenuView();
            assertStylesheet(stage, "lighttheme.css");
            sceneManager.showSavedScenariosView();
            assertStylesheet(stage, "lighttheme.css");
            sceneManager.showSimulationView();
            assertStylesheet(stage, "lighttheme.css");
            return null;
        });
    }

    @Test
    void simulationExit_returnsToMainMenu() throws Exception {
        FxTestSupport.onFxThread(() -> {
            sceneManager.showSimulationView();
            menuItem(stage, "File", "Exit").fire();

            assertEquals("Physics Sim - Main Menu", stage.getTitle());
            return null;
        });
    }

    @Test
    void navigation_canRepeatTenTimesWithoutFailingToLoadViews() throws Exception {
        FxTestSupport.onFxThread(() -> {
            for (int navigationCount = 0; navigationCount < 10; navigationCount++) {
                sceneManager.showStartView();
                button(stage, "Start").fire();
                button(stage, "#startNewButton").fire();
                menuItem(stage, "File", "Exit").fire();
                button(stage, "#backButton").fire();
            }

            assertEquals("Physics Sim - Start", stage.getTitle());
            return null;
        });
    }

    private Button button(Stage currentStage, String selector) {
        Node node = selector.startsWith("#")
                ? currentStage.getScene().lookup(selector)
                : currentStage.getScene().getRoot().lookupAll(".button").stream()
                .filter(Button.class::isInstance)
                .map(Button.class::cast)
                .filter(button -> selector.equals(button.getText()))
                .findFirst()
                .orElse(null);
        assertNotNull(node, "Expected button " + selector + " to be present");
        return (Button) node;
    }

    private MenuItem menuItem(Stage currentStage, String menuText, String itemText) {
        MenuBar menuBar = (MenuBar) currentStage.getScene().lookup(".menu-bar");
        assertNotNull(menuBar, "Expected a menu bar to be present");
        Menu menu = menuBar.getMenus().stream()
                .filter(candidate -> menuText.equals(candidate.getText()))
                .findFirst()
                .orElseThrow();
        return menu.getItems().stream()
                .filter(candidate -> itemText.equals(candidate.getText()))
                .findFirst()
                .orElseThrow();
    }

    private Stage settingsWindow() {
        return Window.getWindows().stream()
                .filter(Stage.class::isInstance)
                .map(Stage.class::cast)
                .filter(Stage::isShowing)
                .filter(window -> "Physics Sim - Settings".equals(window.getTitle()))
                .findFirst()
                .orElse(null);
    }

    private ComboBox<String> themeSelector(Stage settingsStage) {
        @SuppressWarnings("unchecked")
        ComboBox<String> selector = (ComboBox<String>) settingsStage.getScene().lookup("#themeSelector");
        assertNotNull(selector);
        return selector;
    }

    private CheckBox showTooltips(Stage settingsStage) {
        CheckBox checkBox = (CheckBox) settingsStage.getScene().lookup("#showTooltips");
        assertNotNull(checkBox);
        return checkBox;
    }

    private void assertStylesheet(Stage currentStage, String stylesheetName) {
        assertTrue(currentStage.getScene().getRoot().getStylesheets().stream()
                .anyMatch(stylesheet -> stylesheet.endsWith(stylesheetName)),
                "Expected active stylesheet " + stylesheetName);
    }
}
