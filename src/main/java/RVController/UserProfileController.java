package RVController;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.effect.GaussianBlur;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.stage.Window;

import java.io.IOException;

public class UserProfileController {

    @FXML
    private AnchorPane profileAnchorPane;

    @FXML
    private VBox profileMainVBox;

    @FXML
    private ScrollPane profileScrollPane;

    @FXML
    private ImageView imgProfile;

    @FXML
    private Label lblHeaderName;

    @FXML
    private Label lblHeaderEmail;

    @FXML
    private Label lblUserRole;

    @FXML
    private Button btnEditProfile;

    @FXML
    private Label lblUsername;

    @FXML
    private Label lblEmail;

    @FXML
    private Label lblPhone;

    @FXML
    private Label lblJoinedDate;

    @FXML
    private Button logoutBtn;

    @FXML
    private Button btnCancel;

    @FXML
    void clickCancel(ActionEvent event) {
        Node source = (event != null && event.getSource() instanceof Node node) ? node : btnCancel;
        if (source != null && source.getScene() != null && source.getScene().getWindow() instanceof Stage stage) {
            stage.close();
        }
    }
    @FXML
    void clickEditProfile(ActionEvent event) {
        Node targetToBlur = profileAnchorPane != null ? profileAnchorPane : profileScrollPane;
        GaussianBlur blurEffect = new GaussianBlur(12);

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/GUI/UserProfileChange.fxml"));
            Parent popupRoot = loader.load();

            UserMainController.applyThemeTo(popupRoot, getClass());

            Stage popupStage = new Stage();
            popupStage.setTitle("Edit Profile");
            popupStage.initModality(Modality.APPLICATION_MODAL);
            popupStage.initStyle(StageStyle.TRANSPARENT);

            if (event.getSource() instanceof Node sourceNode && sourceNode.getScene() != null) {
                Window ownerWindow = sourceNode.getScene().getWindow();
                popupStage.initOwner(ownerWindow);
            }

            if (targetToBlur != null) {
                targetToBlur.setEffect(blurEffect);
            }

            Scene scene = new Scene(popupRoot);
            scene.setFill(Color.TRANSPARENT);

            String lightUrl = getClass().getResource("/RVModel/desgin.css").toExternalForm();
            String darkUrl = getClass().getResource("/RVModel/desgin2.css").toExternalForm();
            scene.getStylesheets().add(UserMainController.isDarkMode() ? darkUrl : lightUrl);

            popupStage.setScene(scene);
            popupStage.setResizable(false);
            popupStage.showAndWait();
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            if (targetToBlur != null) {
                targetToBlur.setEffect(null);
            }
        }
    }
}