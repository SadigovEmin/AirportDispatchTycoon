package skyways.model;
public class CommercialJet extends Aircraft {

    public CommercialJet(String flightNumber, int requiredFuel, int requiredMeals, int requiredBaggage, int turnaroundTime, double charge) {
        super(flightNumber, requiredFuel, requiredMeals, requiredBaggage, turnaroundTime,charge);
    }

    @Override
    public String getType() {
        return "Commercial Jet";
    }

}