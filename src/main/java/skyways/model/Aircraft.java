package skyways.model;

public abstract class Aircraft {
    private String flightNumber;
    private int requiredFuel;
    private int requiredMeals;
    private int requiredBaggage;
    private int turnaroundTime;
    private double charge;
    
    public Aircraft(String flightNumber, int requiredFuel, int requiredMeals, int requiredBaggage, int turnaroundTime, double charge) {
        this.flightNumber = flightNumber;
        this.requiredFuel = requiredFuel;
        this.requiredMeals = requiredMeals;
        this.requiredBaggage = requiredBaggage;
        this.turnaroundTime = turnaroundTime;
        this.charge = charge;
      
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public int getRequiredFuel() {
        return requiredFuel;
    }

    public int getRequiredMeals(){
        return requiredMeals;
    }

    public int getRequiredBaggage(){
        return requiredBaggage;
    }

    public int getTurnaroundTime() {
        return turnaroundTime;
    }

    public double getCharge(){
        return charge;
    }
    
    @Override
    public String toString(){
        return getFlightNumber() + " (" + getType() + ")";
    }

    public abstract String getType();
}
