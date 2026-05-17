package skyways.ui;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import skyways.manager.DepotManager;
import skyways.manager.FlightQueueManager;

public class DashBoard extends GridPane {
    // Exposing components so MainApp can control them
    public ListView<String> flightQueue = new ListView<>();
    public TextArea logArea = new TextArea();
    public Label budgetLabel = new Label();
    public ProgressBar fuelBar = new ProgressBar();
    public ProgressBar mealBar = new ProgressBar();
    public ProgressBar baggageBar = new ProgressBar();
    public ComboBox<String> resourceSelect = new ComboBox<>();
    public Button clearFlightBtn = new Button("CLEAR NEXT FLIGHT");
    public Button restockBtn = new Button("PURCHASE SUPPLIES ($100)");
    public Button saveBtn = new Button("Save");
    public Button loadBtn = new Button("Load");

    private Label fuelLabel = new Label("Fuel Status: 0");
    private Label mealLabel = new Label("Meal Status: 0");
    private Label baggageLabel = new Label("Baggage Status: 0");



    private DepotManager depotManager;
    private FlightQueueManager flightQueueManager;

    public DashBoard(DepotManager depotManager, FlightQueueManager flightQueueManager) {
        
        this.depotManager =depotManager;
        this.flightQueueManager = flightQueueManager;


        this.setHgap(20);
        this.setVgap(20);
        this.setPadding(new Insets(20));
        HBox saveLoadBox = new HBox(10); // 10px spacing
        saveLoadBox.getChildren().addAll(saveBtn, loadBtn);
        // Setup Layout
        this.add(createCard("1. Task Queue", flightQueue, clearFlightBtn), 0, 0);
        this.add(createCard("2. Resource Chain", setupDepotBox(), null), 1, 0);
        this.add(createCard("3. SUPPLY CHAIN", setupSupplyBox(), restockBtn), 0, 1);
        this.add(createCard("4. SYSTEM LOG", logArea, null), 1, 1);
        this.add(createCard("SAVE/LOAD",saveLoadBox,null),1,2);

        ColumnConstraints col = new ColumnConstraints();
        col.setPercentWidth(50);
        this.getColumnConstraints().addAll(col, col);

        styleComponents();
        updateStats();
    }

    private VBox setupDepotBox() {
        VBox box = new VBox(10);
        fuelBar.setMaxWidth(Double.MAX_VALUE);
        mealBar.setMaxWidth(Double.MAX_VALUE);
        baggageBar.setMaxWidth(Double.MAX_VALUE);
        int fuel = depotManager.getInventory().getOrDefault("Fuel", 0);
        int meals = depotManager.getInventory().getOrDefault("Meals", 0); // Note the 's'
        int baggage = depotManager.getInventory().getOrDefault("Baggage", 0);

        box.getChildren().addAll(

            budgetLabel, 
            fuelLabel, fuelBar,
            mealLabel, mealBar,
            baggageLabel, baggageBar
        );

        return box;
    }

    private VBox setupSupplyBox() {
        VBox box = new VBox(10);
        resourceSelect.getItems().addAll("Fuel", "Meals", "Baggage");
        resourceSelect.setMaxWidth(Double.MAX_VALUE);
        box.getChildren().addAll(new Label("Select Resource:"), resourceSelect);
        return box;
    }

    private VBox createCard(String title, Region content, Button btn) {
        VBox card = new VBox(10);
        card.setStyle("-fx-background-color: white; -fx-border-color: #dcdcdc; -fx-padding: 15;");
        Label lbl = new Label(title);
        lbl.setFont(Font.font("Arial", FontWeight.BOLD, 12));
        card.getChildren().addAll(lbl, new Separator(), content);
        if (btn != null) card.getChildren().add(btn);
        VBox.setVgrow(content, Priority.ALWAYS);
        return card;
    }

    public void updateStats() {
        
        int fuel = depotManager.getResource("Fuel");
        int meals = depotManager.getResource("Meals");
        int baggage = depotManager.getResource("Baggage");
        fuelLabel.setText("Fuel Status: " + fuel);
        fuelBar.setProgress(fuel / 10000.0);

        mealLabel.setText("Meal Status: " + meals);
        mealBar.setProgress(meals / 500.0); // Assuming 500 is max for meals

        baggageLabel.setText("Baggage Status: " + baggage);
        baggageBar.setProgress(baggage / 1000.0);

        budgetLabel.setText(String.format("CURRENT BUDGET: $%.2f", depotManager.getBudget()));
    
    }

    private void styleComponents() {
        logArea.setStyle("-fx-control-inner-background: black; -fx-text-fill: lime; -fx-font-family: 'Courier New';");
        clearFlightBtn.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; -fx-font-weight: bold;");
        restockBtn.setStyle("-fx-background-color: #e67e22; -fx-text-fill: white; -fx-font-weight: bold;");

        // Adjust button styles to match your theme in styleComponents()
        saveBtn.setStyle("-fx-background-color: #2ecc71; -fx-text-fill: white; -fx-font-weight: bold;");
        loadBtn.setStyle("-fx-background-color: #29128f; -fx-text-fill: white; -fx-font-weight: bold;");

        // Set buttons to expand equally within the HBox
        HBox.setHgrow(saveBtn, Priority.ALWAYS);
        HBox.setHgrow(loadBtn, Priority.ALWAYS);
        saveBtn.setMaxWidth(Double.MAX_VALUE);
        loadBtn.setMaxWidth(Double.MAX_VALUE);
    }
}