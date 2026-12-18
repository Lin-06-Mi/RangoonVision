package RVController;

import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class UserDashboardRouteController {

    @FXML
    private StackPane routeViewContainer;

    @FXML
    private VBox mainContentVBox;

    @FXML
    void closeStopsPane(ActionEvent event) {
        showRoutesList();
    }

    @FXML
    void clickRouteCard(MouseEvent event) {
        VBox clickedCard = findParentCard(event.getSource());
        if (clickedCard == null) {
            return;
        }

        String routeCode = extractRouteCode(clickedCard);

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/GUI/UserDashboard_Route_BusStop.fxml"));
            Parent busStopsPane = loader.load();

            // လက်ရှိ dark/light theme ကို busStopsPane ပေါ် တန်းထည့်ပေးမယ်
            UserMainController.applyThemeTo(busStopsPane, getClass());

            UserDashboardRouteBusStopController stopsController = loader.getController();
            stopsController.setRouteData(routeCode, () -> showRoutesList());

            routeViewContainer.getChildren().setAll(busStopsPane);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void showRoutesList() {
        UserMainController.applyThemeTo(mainContentVBox, getClass());
        routeViewContainer.getChildren().setAll(mainContentVBox);
    }

    private VBox findParentCard(Object source) {
        if (!(source instanceof Node)) {
            return null;
        }
        Node current = (Node) source;
        while (current != null) {
            if (current instanceof VBox && current.getStyleClass().contains("item-card")) {
                return (VBox) current;
            }
            current = current.getParent();
        }
        return null;
    }

    private String extractRouteCode(VBox card) {
        for (Node child : card.getChildren()) {
            if (child instanceof Label && child.getStyleClass().contains("route-code")) {
                return ((Label) child).getText().trim();
            }
        }
        return "Route";
    }
}