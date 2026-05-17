package skyways.service;
import skyways.model.Aircraft;

public class CateringVan implements IGroundService{
    @Override
    public boolean canService(Aircraft plane){
        return plane.getRequiredMeals() > 0;
    }

    @Override
    public String serviceFlight(Aircraft plane){
        return("Serving Meals: " + plane.getRequiredMeals() + ", " + plane.getFlightNumber());
    }
    
}
