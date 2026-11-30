package fyzzbox.physicsapp.app;

import fyzzbox.physicsapp.controller.MenuController;
import fyzzbox.physicsapp.controller.ScenarioListController;
import fyzzbox.physicsapp.controller.SettingsWindowController;
import fyzzbox.physicsapp.controller.SimulationController;
import fyzzbox.physicsapp.controller.StartController;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.Window;

import java.io.IOException;

public class SceneManager {
    private static final double DEFAULT_WIDTH = 1200;
    private static final double DEFAULT_HEIGHT = 800;

    private final Stage stage;
    private final AppPreferences appPreferences;

    public SceneManager(Stage stage) {
        this(stage, new AppPreferences());
    }

    public SceneManager(Stage stage, AppPreferences appPreferences) {
        this.stage = stage;
        this.appPreferences = appPreferences;
    }

    public void showStartView() {
        showView(themeView("dark/start_view.fxml", "light/start_view_light.fxml"));
        stage.setTitle("Physics Sim - Start");
    }

    public void showMainMenuView() {
        showView(themeView("dark/menu_view.fxml", "light/menu_view_light.fxml"));
        stage.setTitle("Physics Sim - Main Menu");
    }

    public void showSavedScenariosView() {
        showView(themeView("dark/saved_scenario_dark.fxml", "light/saved_scenario_light.fxml"));
        stage.setTitle("Physics Sim - Saved Scenarios");
    }

    public void showSimulationView() {
        showView(themeView("dark/sim_view.fxml", "light/sim_view_light.fxml"));
        stage.setTitle("Physics Sim - Simulation");
    }

    public void showSettingsWindow() {
        String fxmlPath = themeView("dark/settings-window.fxml", "light/settings_window_light.fxml");
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            Parent root = loader.load();
            SettingsWindowController controller = loader.getController();

            Stage settingsStage = new Stage();
            settingsStage.initOwner(stage);
            settingsStage.initModality(Modality.WINDOW_MODAL);
            settingsStage.setTitle("Physics Sim - Settings");
            Scene settingsScene = new Scene(root);
            applyTheme(settingsScene);
            settingsStage.setScene(settingsScene);
            controller.setSceneManager(this);
            controller.setSettingsStage(settingsStage);
            settingsStage.show();
        } catch (IOException e) {
            throw new IllegalStateException("Could not load FXML: " + fxmlPath, e);
        }
    }

    public AppPreferences getAppPreferences() {
        return appPreferences;
    }

    public void applyThemeToOpenWindows() {
        for (Window window : Window.getWindows()) {
            if (window instanceof Stage openStage && openStage.getScene() != null) {
                applyTheme(openStage.getScene());
            }
        }
    }

    public void exitApplication() {
        stage.close();
    }

    private void showView(String fxmlPath) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            Parent root = loader.load();
            wireController(loader.getController());

            Scene scene = new Scene(root, DEFAULT_WIDTH, DEFAULT_HEIGHT);
            applyTheme(scene);
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            throw new IllegalStateException("Could not load FXML: " + fxmlPath, e);
        }
    }

    private String themeView(String darkView, String lightView) {
        String view = AppPreferences.DEFAULT_THEME.equals(appPreferences.getTheme()) ? darkView : lightView;
        return "/fyzzbox/physicsapp/view/fxml/" + view;
    }

    private void applyTheme(Scene scene) {
        if (scene == null) {
            return;
        }
        String stylesheet = getClass().getResource(
                "/fyzzbox/physicsapp/view/css/"
                        + (AppPreferences.DEFAULT_THEME.equals(appPreferences.getTheme())
                        ? "darktheme.css" : "lighttheme.css")).toExternalForm();
        replaceStylesheets(scene.getRoot(), stylesheet);
    }

    private void replaceStylesheets(Parent parent, String stylesheet) {
        for (int index = 0; index < parent.getStylesheets().size(); index++) {
            String currentStylesheet = parent.getStylesheets().get(index);
            if (currentStylesheet.endsWith("/darktheme.css")
                    || currentStylesheet.endsWith("/lighttheme.css")) {
                parent.getStylesheets().set(index, stylesheet);
            }
        }
        for (Node child : parent.getChildrenUnmodifiable()) {
            if (child instanceof Parent childParent) {
                replaceStylesheets(childParent, stylesheet);
            }
        }
    }

    private void wireController(Object controller) {
        if (controller instanceof StartController startController) {
            startController.setSceneManager(this);
            return;
        }
        if (controller instanceof MenuController menuController) {
            menuController.setSceneManager(this);
            return;
        }
        if (controller instanceof ScenarioListController scenarioListController) {
            scenarioListController.setSceneManager(this);
            return;
        }
        if (controller instanceof SimulationController simulationController) {
            simulationController.setSceneManager(this);
        }
    }
}
