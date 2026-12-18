package RVController;

import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UserDashboardRouteBusStopController {

    @FXML
    private Button btnBackToRoutes;

    @FXML
    private Label lblStopsTitle;

    @FXML
    private Label lblStopsSubtitle;

    @FXML
    private VBox favListContainer;

    private Runnable onBackCallback;
    private final Map<String, List<String>> routeStopsMap = new HashMap<>();

    @FXML
    public void initialize() {
        routeStopsMap.put("YBS 88", Arrays.asList("Yangon International Airport", "8 Mile", "Hledan", "Sule / City Center"));
        routeStopsMap.put("YBS 11", Arrays.asList("South Dagon", "Thaketa", "Pazundaung", "Sule"));
        routeStopsMap.put("YBS 20", Arrays.asList("North Dagon", "Kaba Aye", "Yankin", "Kyauktada"));
        routeStopsMap.put("YBS 37", Arrays.asList("Hlaing Tharyar", "Insein", "Hledan", "Sule"));
        routeStopsMap.put("YBS 58", Arrays.asList("Shwe Pyi Thar", "8 Mile", "Mayangone", "Sule"));
        routeStopsMap.put("YBS 72", Arrays.asList("Thaketa", "Dawbon", "Pazundaung", "Bogyoke Market"));
        routeStopsMap.put("YBS 96", Arrays.asList("Mingalardon", "Shwe Pyi Thar", "Hlaing", "Insein"));
        routeStopsMap.put("YBS 112", Arrays.asList("Dagon Seikkan", "Thaketa", "Botahtaung", "Sule"));
    }

    public void setRouteData(String routeCode, Runnable onBackCallback) {
        this.onBackCallback = onBackCallback;
        List<String> stops = routeStopsMap.getOrDefault(
                routeCode,
                Collections.singletonList("No bus stops found for " + routeCode)
        );

        if (lblStopsTitle != null) {
            lblStopsTitle.setText(routeCode + " — Bus Stops");
        }
        if (lblStopsSubtitle != null) {
            lblStopsSubtitle.setText(stops.size() + " stops along this route");
        }

        if (favListContainer != null) {
            favListContainer.getChildren().clear();
            for (int i = 0; i < stops.size(); i++) {
                HBox stopCard = new HBox();
                stopCard.setAlignment(Pos.CENTER_LEFT);
                stopCard.setMaxWidth(Double.MAX_VALUE);
                stopCard.getStyleClass().add("item-card");

                Label stopLabel = new Label((i + 1) + ". " + stops.get(i));
                stopLabel.getStyleClass().add("route-code");

                stopCard.getChildren().add(stopLabel);
                favListContainer.getChildren().add(stopCard);
            }
        }
    }

    @FXML
    private void handleBack() {
        if (onBackCallback != null) {
            onBackCallback.run();
        }
    }
}