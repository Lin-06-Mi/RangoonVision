package RVController;

import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;

public class UserMainController implements Initializable {

    @FXML
    private BorderPane mainPane;

    @FXML
    private ImageView imgView;

    @FXML
    private Label lblLogoTitle1;

    @FXML
    private Button btnprofile;

    @FXML
    private ScrollPane homepane;

    @FXML
    private TextField txtsearch;

    @FXML
    private Button btnmode;

    @FXML
    private Button btnHome;

    @FXML
    private Button btnRoute;

    @FXML
    private Button btnSetting;

    @FXML
    private Button btnLogout;

    @FXML
    private Label lblActiveRouteNum;

    @FXML
    private Label lblActiveRouteName;

    @FXML
    private Label lblActiveEta;

    @FXML
    private Label lblActiveStatus;

    @FXML
    private Label lblDetailSubtitle;

    @FXML
    private Label lblStopsCount;

    @FXML
    private VBox vboxTimelineStops;

    @FXML
    private VBox upcomingBusesContainer;

    private boolean isDark = false;
    private static boolean currentDarkMode = false;
    private Node defaultHomePane;
    private List<Button> navButtons;

    public static boolean isDarkMode() {
        return currentDarkMode;
    }

    public static String getActiveStylesheetUrl(Class<?> clazz) {
        String path = currentDarkMode ? "/RVModel/desgin2.css" : "/RVModel/desgin.css";
        return clazz.getResource(path).toExternalForm();
    }

    public static void applyThemeTo(Parent target, Class<?> clazz) {
        if (target == null) {
            return;
        }
        String lightUrl = clazz.getResource("/RVModel/desgin.css").toExternalForm();
        String darkUrl = clazz.getResource("/RVModel/desgin2.css").toExternalForm();
        String activeUrl = currentDarkMode ? darkUrl : lightUrl;

        target.getStylesheets().removeAll(lightUrl, darkUrl);
        if (!target.getStylesheets().contains(activeUrl)) {
            target.getStylesheets().add(activeUrl);
        }
    }

    private void applyCurrentTheme(Parent target) {
        applyThemeTo(target, getClass());
    }

    public void loadCenterView(String fxmlPath) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
        Parent view = loader.load();
        applyCurrentTheme(view);
        mainPane.setCenter(view);
    }

    @FXML
    void clickmode(ActionEvent event) {
        isDark = !isDark;
        currentDarkMode = isDark;

        String lightUrl = getClass().getResource("/RVModel/desgin.css").toExternalForm();
        String darkUrl = getClass().getResource("/RVModel/desgin2.css").toExternalForm();
        String activeUrl = isDark ? darkUrl : lightUrl;

        // ပင်မ pane ကို ပြောင်းမယ်
        applyCurrentTheme(mainPane);

        // လက်ရှိ center ထဲမှာ ပွင့်နေတဲ့ pane (ဥပမာ Routes / Bus Stops pane) ကိုလည်း တန်းပြောင်းမယ်
        if (mainPane.getCenter() instanceof Parent currentCenter) {
            applyCurrentTheme(currentCenter);
        }

        // Scene ရှိရင် Scene ပေါ်လည်း ထည့်မယ်
        if (mainPane.getScene() != null) {
            mainPane.getScene().getStylesheets().removeAll(lightUrl, darkUrl);
            if (!mainPane.getScene().getStylesheets().contains(activeUrl)) {
                mainPane.getScene().getStylesheets().add(activeUrl);
            }
        }

        btnmode.setText(isDark ? "☀ Light" : "☀ Dark");
    }

    @FXML
    void clickprofile(ActionEvent event) throws IOException {
        loadCenterView("/GUI/UserProfile.fxml");
        setActiveNav(btnprofile);
    }

    @FXML
    void clickHome(ActionEvent event) throws IOException {
        if (defaultHomePane != null) {
            if (defaultHomePane instanceof Parent homeParent) {
                applyCurrentTheme(homeParent);
            }
            mainPane.setCenter(defaultHomePane);
        }
        setActiveNav(btnHome);
    }

    @FXML
    void clickRoute(ActionEvent event) throws IOException {
        loadCenterView("/GUI/UserDashboard_Route.fxml");
        setActiveNav(btnRoute);
    }

    @FXML
    void clicksetting(ActionEvent event) throws IOException {
        loadCenterView("/GUI/UserSettings.fxml");
        setActiveNav(btnSetting);
    }

    @FXML
    void clicksearch(ActionEvent event) {

    }
    @FXML
    void clickLogout(ActionEvent event) {

    }


    @Override
    public void initialize(URL arg0, ResourceBundle arg1) {
        defaultHomePane = mainPane.getCenter();
        if (defaultHomePane instanceof Parent homeParent) {
            applyCurrentTheme(homeParent);
        }
        applyCurrentTheme(mainPane);

        navButtons = List.of(btnHome, btnRoute, btnprofile, btnSetting);
        setActiveNav(btnHome);
    }

    private void setActiveNav(Button activeButton) {
        if (activeButton == null || navButtons == null) {
            return;
        }
        for (Button btn : navButtons) {
            btn.getStyleClass().remove("nav-active");
        }
        if (!activeButton.getStyleClass().contains("nav-active")) {
            activeButton.getStyleClass().add("nav-active");
        }
    }
}