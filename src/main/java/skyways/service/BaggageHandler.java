package skyways.service;
import skyways.model.Aircraft;

public class BaggageHandler implements IGroundService {
    @Override
    public boolean canService(Aircraft plane){
        return plane.getRequiredBaggage() > 0;
    }

    @Override
    public String serviceFlight(Aircraft plane){
        return("Handling Baggages " + plane.getRequiredBaggage() + ", " + plane.getFlightNumber());
    }
}
