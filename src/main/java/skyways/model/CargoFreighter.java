package skyways.model;
public class CargoFreighter extends Aircraft {

    public CargoFreighter(String flightNumber, int requiredFuel, int requiredMeals, int requiredBaggage, int turnaroundTime, double charge) {
        super(flightNumber, requiredFuel,requiredMeals,requiredBaggage, turnaroundTime,charge);
    }

    @Override
    public String getType() {
        return "Cargo Freighter";
    }
}