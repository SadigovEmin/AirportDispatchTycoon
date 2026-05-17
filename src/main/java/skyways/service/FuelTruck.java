package skyways.service;

import skyways.model.Aircraft;

public class FuelTruck implements IGroundService {
    @Override
    public boolean canService(Aircraft plane){

        return plane.getRequiredFuel() > 0;

    }

    @Override 
    public String serviceFlight(Aircraft plane){
        return("Fuelling: " + plane.getRequiredFuel() +", " + plane.getFlightNumber());
    }
}
