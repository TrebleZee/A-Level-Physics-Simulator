package fyzzbox.physicsapp.app;

import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.stage.Stage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class SceneManagerTest {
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
            sceneManager = new SceneManager(stage);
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
}
