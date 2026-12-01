package RVController;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class DriverDashboardHomeController {

    @FXML
    private Button btnStart;

    @FXML
    private Button btnEnd;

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

}
