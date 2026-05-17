package skyways.manager;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;

import skyways.model.Aircraft;
import skyways.model.CargoFreighter;
import skyways.model.CommercialJet;
import skyways.model.PrivateCharter;
import skyways.ui.DashBoard;

public class SaveLoadManager {
    private DepotManager depot;
    private FlightQueueManager queueManager;
    private DashBoard ui;

    public SaveLoadManager(DepotManager depotManager, FlightQueueManager flightQueueManager,DashBoard ui ) {
        this.depot = depotManager;
        this.queueManager = flightQueueManager;
        this.ui = ui;
    }

    public void saveGame(String path) throws IOException {
        try (BufferedWriter out = new BufferedWriter(new FileWriter(path))) {
            out.write("budget=" + depot.getBudget() + "\n\n");
            out.write("#Resources\n");
            for (Map.Entry<String, Integer> e : depot.getInventory().entrySet()) {
                out.write(e.getKey() + "=" + e.getValue() + "\n");
            }
            out.write("\n#Queue\n");
            for (Aircraft a : queueManager.getQueue()) {
                out.write(a.getClass().getSimpleName() + "," +
                        a.getFlightNumber() + "," +
                        a.getRequiredFuel() + "," +
                        a.getRequiredMeals() + "," +
                        a.getRequiredBaggage() + "," +
                        a.getTurnaroundTime() + "," +
                        a.getCharge() + "\n");
            }
        }
    }

    public void loadGame(String path) throws IOException {
        try (BufferedReader in = new BufferedReader(new FileReader(path))) {

            String line = in.readLine();
            depot.setBudget(Double.parseDouble(line.split("=")[1]));


            while ((line = in.readLine()) != null && !line.equals("#Resources")) {}

            while ((line = in.readLine()) != null && !line.trim().isEmpty()) {
                String[] parts = line.split("=");
                depot.setResource(parts[0], Integer.parseInt(parts[1]));
            }


            while ((line = in.readLine()) != null && !line.equals("#Queue")) {}

            Queue<Aircraft> newQueue = new LinkedList<>();
            while ((line = in.readLine()) != null && !line.trim().isEmpty()) {
                String[] parts = line.split(",");
                String type = parts[0];
                String flightNum = parts[1];
                int fuel = Integer.parseInt(parts[2]);
                int meals = Integer.parseInt(parts[3]);
                int baggage = Integer.parseInt(parts[4]);
                int turnaround = Integer.parseInt(parts[5]);
                double charge = Double.parseDouble(parts[6]);

                Aircraft a;
                switch (type) {
                    case "CommercialJet":
                        a = new CommercialJet(flightNum, fuel, meals, baggage, turnaround, charge);
                        break;
                    case "CargoFreighter":
                        a = new CargoFreighter(flightNum, fuel, meals, baggage, turnaround, charge);
                        break;
                    default:
                        a = new PrivateCharter(flightNum, fuel, meals, baggage, turnaround, charge);
                }
                newQueue.add(a);
            }
            queueManager.setQueue(newQueue);

            ui.flightQueue.getItems().clear();
            for (Aircraft a : queueManager.getAllFlights()){
                ui.flightQueue.getItems().add(a.toString());
            }

        }
    }
}