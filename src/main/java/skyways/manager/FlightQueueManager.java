package skyways.manager;
import java.util.*;
import skyways.MainApp;
import skyways.model.*;
import skyways.service.BaggageHandler;
import skyways.service.CateringVan;
import skyways.service.FuelTruck;
import skyways.service.IGroundService;

public class FlightQueueManager {
    private LinkedList<Aircraft> queue;
    private DepotManager depot;

    public FlightQueueManager(DepotManager depot){
        queue = new LinkedList();
        this.depot = depot;
    }

    public void addFlight(Aircraft aircraft){
        queue.add(aircraft);
    }

    public Queue<Aircraft> getQueue() {
        return queue;
    }
    public void setQueue(Queue<Aircraft> newQueue){
        this.queue = new LinkedList<>(newQueue);
    }


    public String getNextFlight(){
        Aircraft plane = queue.peek();

        ArrayList<IGroundService> services = new ArrayList<>();
        services.add(new FuelTruck());
        services.add(new CateringVan());
        services.add(new BaggageHandler());

        

        if(plane!=null){
            StringBuilder finalText = new StringBuilder();
            if(depot.hasEnough(plane)){
                for(IGroundService service : services){
                    if(service.canService(plane)){
                        finalText.append(service.serviceFlight(plane) + '\n') ;
                    }                    
                }
                finalText.append("SUCCESS: Cleared " + plane.getFlightNumber() + " for takeoff!");
                depot.consume(plane);
                queue.poll();
                return finalText.toString();
            }else{
                
                String insufficientResources = depot.insufficientResources(plane).toString();

                finalText.append("ERROR: Cannot clear " + plane.getFlightNumber() + " - Insufficient " + insufficientResources +"!\n") ;
                 return finalText.toString();
                
            }


        }else{
            return "There is no Flight to clear!";
        }
        
        

    }

    public List<Aircraft> getAllFlights(){
        return new ArrayList<>(queue);
    }

    public boolean isEmpty(){
        return queue.isEmpty();
    }

}
