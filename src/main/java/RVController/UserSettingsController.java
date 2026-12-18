package RVController;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;

public class UserSettingsController {

    @FXML
    private AnchorPane appSettingsAnchorPane;

    @FXML
    private VBox appSettingsMainVBox;

    @FXML
    private ScrollPane appSettingsScrollPane;

    @FXML
    private ImageView ivSettingsAvatar;

    @FXML
    private Label lblSettingsUserName;

    @FXML
    private Label lblSettingsUserRole;

    @FXML
    private Button btnSettingsChangePhoto;

    @FXML
    private Button btnOpenProfileTab;

    @FXML
    private CheckBox chkCompactCards;

    @FXML
    private ComboBox<?> cmbDefaultRoute;

    @FXML
    private ComboBox<?> cmbRefreshInterval;

    @FXML
    private CheckBox chkArrivalAlerts;

    @FXML
    private Button btnSaveSettings;

    @FXML
    private Button btnResetSettings;

    @FXML
    private Button btnSettingsLogout;

    @FXML
    void handleChangePhoto(ActionEvent event) {

    }

    @FXML
    void handleLogout(ActionEvent event) {

    }

    @FXML
    void handleOpenProfile(ActionEvent event) {

    }

    @FXML
    void handleResetSettings(ActionEvent event) {

    }

    @FXML
    void handleSaveSettings(ActionEvent event) {

    }

}
