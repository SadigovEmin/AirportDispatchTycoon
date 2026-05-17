package skyways.service;
import skyways.model.*;
import java.util.Random;

public class FlightGenerator {
    private static Random random = new Random();

    public static Aircraft generateFlight(){
        int r = random.nextInt(6); // 0 1 2 3 4 5

        switch(r){
            case 0:
                return new CommercialJet("Boeing 737",1000, 140, 40,50, 500.50);
                
            case 1: 
                return new CommercialJet("Airbus A330neo", 500, 60, 40,0, 900.21);
            
            case 2:
                return new CargoFreighter("Boeing 777F", 0, 0, 240, 500, 200);
               
            
            case 3:
                return new CargoFreighter("Lockheed C-5M Super Galaxy",704, 0,10,0, 230 );

            case 4:
                return new PrivateCharter("Boeing Business Jet BBJ", 1000, 5, 10,0, 89.7);

            default:
                return new PrivateCharter("F-35", 3000, 0, 6,0, 1300.30);
        }
    }
}
