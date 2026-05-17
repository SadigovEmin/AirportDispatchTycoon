package skyways.model;
public class PrivateCharter extends Aircraft {

    public PrivateCharter(String flightNumber, int requiredFuel, int requiredMeals,int requiredBaggage, int turnaroundTime, double charge) {
        super(flightNumber, requiredFuel, requiredMeals, requiredBaggage, turnaroundTime, charge);
    }

    @Override
    public String getType() {
        return "Private Charter";
    }
}