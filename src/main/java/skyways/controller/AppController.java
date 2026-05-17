package skyways.controller;
import skyways.service.*;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;

import skyways.ui.DashBoard;
import skyways.manager.*;
import skyways.service.*;
import skyways.model.*;

public class AppController {

    private DashBoard ui;
    private DepotManager depotManager;
    private FlightQueueManager queueManager;
    

    public AppController(DashBoard ui, DepotManager depotManager, FlightQueueManager queueManager) {
        this.ui = ui;
        this.queueManager = queueManager;
        this.depotManager = depotManager;

        startSimulation();
    }

    public FlightQueueManager getQueueManager(){
        return queueManager;
    }

    private void startSimulation() {

        Timeline timeline = new Timeline(
            new KeyFrame(Duration.seconds(3), e -> {

                Aircraft flight = FlightGenerator.generateFlight();
                queueManager.addFlight(flight);

                ui.flightQueue.getItems().add(
                    flight.getFlightNumber() + " (" + flight.getType() + ")"
                );

                ui.logArea.appendText(
                    "WARNING: New Arrival - " + flight.getFlightNumber() + "(" + flight.getType() + ")\n"
                );
            })
        );

        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
    }
}