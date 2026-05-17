package skyways;

import skyways.controller.*;
import skyways.manager.DepotManager;
import skyways.manager.FlightQueueManager;
import skyways.manager.SaveLoadManager;
import skyways.service.FlightGenerator;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import skyways.ui.DashBoard;

public class MainApp extends Application {
    
    private DashBoard ui;
    private DepotManager depotManager;
    private FlightQueueManager flightQueueManager ;
    private AppController controller;
    private SaveLoadManager saveLoadManager;


    @Override
    public void start(Stage stage) {

        this.depotManager = new DepotManager();
        this.flightQueueManager = new FlightQueueManager(depotManager);
        this.ui = new DashBoard(depotManager, flightQueueManager);
        this.controller = new AppController(ui, depotManager, flightQueueManager);
        this.saveLoadManager = new SaveLoadManager(depotManager, flightQueueManager,ui);
        


        BorderPane root = new BorderPane();
        root.setCenter(ui);

        // --- BUTTON STUBS (Placeholder Logic) ---
        FlightQueueManager flightQueueManager = controller.getQueueManager();
        
        ui.clearFlightBtn.setOnAction(e -> {
            // Logic: Get the result from the manager
            String result = flightQueueManager.getNextFlight();
    
            // Visual: Update the Log
            ui.logArea.appendText(result + "\n");

            //  Visual: Remove the top item from the ListView if successful

            if (!ui.flightQueue.getItems().isEmpty() && !result.startsWith("ERROR")) {

                 ui.flightQueue.getItems().remove(0); 
            }

            ui.updateStats();
        });

        ui.restockBtn.setOnAction(e -> {
            String selected = ui.resourceSelect.getValue();
            if (selected != null) {
                ui.logArea.appendText(depotManager.reStock(selected, 100, 100.0) + "\n");
            } else {
                ui.logArea.appendText("[WARNING] Please select a resource first!\n");
            }
            

            ui.updateStats();
        });

        
        ui.saveBtn.setOnAction(e -> {
            try {
                saveLoadManager.saveGame("save.txt");
                ui.logArea.appendText("Game saved.\n");
            } catch (Exception ex) {
                ui.logArea.appendText("Save failed: " + ex.getMessage() + "\n");
            }
        });

        ui.loadBtn.setOnAction(e -> {
            try {
                saveLoadManager.loadGame("save.txt");
                ui.logArea.appendText("Game loaded.\n");
            } catch (Exception ex) {
            ui.logArea.appendText("Load failed: " + ex.getMessage() + "\n");
            }
            ui.updateStats();
        });

        
        initializePlaceholderData();

        stage.setScene(new Scene(root, 1000, 750));
        stage.setTitle("Skyways Dispatch Tycoon");
        stage.show();


    }

    private void initializePlaceholderData() {

        ui.budgetLabel.setText("CURRENT BUDGET: $" + depotManager.getBudget());
        ui.fuelBar.setProgress(depotManager.getResource("Fuel")/ (double) depotManager.getMAX_FUEL());
        ui.mealBar.setProgress( depotManager.getResource("Meals") / (double) depotManager.getMAX_MEALS());
        ui.baggageBar.setProgress(depotManager.getResource("Baggage") / (double) depotManager.getMAX_BAGGAGE());
        
       
        
    }

    public static void main(String[] args) {
        launch(args);
    }
}