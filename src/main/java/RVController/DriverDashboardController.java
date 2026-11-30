package RVController;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;

public class DriverDashboardController implements Initializable {

    @FXML
    private BorderPane mainPane;

    @FXML
    private Label lblLogoTitle1;

    @FXML
    private Button btnHome;

    @FXML
    private Button btnprofile;

    @FXML
    private ScrollPane DriverControlPane;

    @FXML
    private Button btnStart;

    @FXML
    private Button btnEnd;
    public void loadCenterView(String fxmlPath) throws IOException {
        Parent view=FXMLLoader.load(getClass().getResource(fxmlPath));
        mainPane.setCenter(view);
    }
    @FXML
    void clickEnd(ActionEvent event) {
        if (btnStart.getStyleClass().contains("trip-active")) {
            btnStart.getStyleClass().remove("trip-active");
            btnStart.setText("🚀 Start Trip");
            btnStart.setDisable(false);
        }


        if (!btnEnd.getStyleClass().contains("trip-active")) {
            btnEnd.getStyleClass().add("trip-active");
            btnEnd.setText("✅ Trip Ended");
        }
    }

    @FXML
    void clickHome(ActionEvent event) throws IOException {
        loadCenterView("/view/DriverDashboardHome.fxml");
    }

    @FXML
    void clickStart(ActionEvent event) {
        if (!btnStart.getStyleClass().contains("trip-active")) {
            btnStart.getStyleClass().add("trip-active");
            btnStart.setText("✅ Trip Running...");
            btnStart.setDisable(true);


            btnEnd.getStyleClass().remove("trip-active");
            btnEnd.setText("🛑 End Trip");
            btnEnd.setDisable(false);
        }
    }

    @FXML
    void clickprofile(ActionEvent event) throws IOException {
        loadCenterView("/view/DriverProfile.fxml");
    }
    @Override
    public void initialize(URL arg0, ResourceBundle arg1) {
        // TODO Auto-generated method stub

    }

}
