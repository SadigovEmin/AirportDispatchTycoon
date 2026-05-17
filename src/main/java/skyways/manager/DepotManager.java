package skyways.manager;
import java.util.*;
import skyways.model.*;

public class DepotManager {
    private  HashMap<String, Integer> inventory;
    private  double budget;
    private final int MAX_FUEL = 10000;
    private final int MAX_MEALS = 500;
    private final int MAX_BAGGAGE = 1000;

    public DepotManager(){
        inventory = new HashMap<>();

        inventory.put("Fuel",10000);
        inventory.put("Meals",500);
        inventory.put("Baggage", 1000);
        this.budget = 9999.0;
    }

    public int getResource(String resource){
        return inventory.getOrDefault(resource, 0);
    }
    public void setResource(String resource, int amount) {
        this.inventory.put(resource, amount);
    }
    public double getBudget(){
        return this.budget;
    }
    public void setBudget(double budget){
        this.budget = budget;
    }
    public Map<String, Integer> getInventory(){
        return new HashMap<>(inventory);
    }
    public int getMAX_FUEL(){
        return MAX_FUEL;
    }
    public int getMAX_MEALS(){
        return MAX_MEALS;
    }
    public int getMAX_BAGGAGE(){
        return MAX_BAGGAGE;
    }



    public  boolean hasEnough(Aircraft plane){
        int fuel = inventory.get("Fuel");
        int meal = inventory.getOrDefault("Meals", 0);
        int baggage = inventory.getOrDefault("Baggage",0);

        return (fuel >= plane.getRequiredFuel() && meal>= plane.getRequiredMeals() && baggage >= plane.getRequiredBaggage());
    }

    public void consume(Aircraft plane){
        inventory.put("Fuel", inventory.get("Fuel") - plane.getRequiredFuel());
        inventory.put("Meals", inventory.get("Meals") - plane.getRequiredMeals());
        inventory.put("Baggage", inventory.get("Baggage") - plane.getRequiredBaggage());

        this.budget+=plane.getCharge();
    }

    public  ArrayList<String> insufficientResources(Aircraft plane){
        ArrayList<String> arr = new ArrayList<>();
        int fuel = inventory.getOrDefault("Fuel",0);
        int meal = inventory.getOrDefault("Meals", 0);
        int baggage = inventory.getOrDefault("Baggage",0);
        if(fuel < plane.getRequiredFuel()) arr.add("Fuel");
        if(meal < plane.getRequiredMeals()) arr.add("Meal");
        if(baggage < plane.getRequiredBaggage()) arr.add("Baggage");

        return arr;
        
    }


    public  String reStock(String resource, int amount, double price){

        double totalCost =  price;
        int finalAmount = inventory.getOrDefault(resource, 0) + amount;

        if(budget>= totalCost){

            if(resource.equals("Fuel") && finalAmount > MAX_FUEL){
                if(inventory.getOrDefault("Fuel", 0) < MAX_FUEL){
                    this.budget -= totalCost;
                }
                inventory.put(resource, MAX_FUEL);
                return "Depo is full "+"Cannot stock more than " + MAX_FUEL + "L of Fuel";

            }else if(resource.equals("Meals") && finalAmount > MAX_MEALS){
                if(inventory.getOrDefault("Meals", 0) < MAX_MEALS){
                    this.budget -= totalCost;
                }
                inventory.put(resource, MAX_MEALS);
                return"Depo is full " + "Cannot stock more than " + MAX_MEALS + " Meals";
            }else if(resource.equals("Baggage") && finalAmount > MAX_BAGGAGE){
                if(inventory.getOrDefault("Baggage", 0) < MAX_BAGGAGE){
                    this.budget -= totalCost;
                }
                inventory.put(resource, MAX_BAGGAGE);
                return "Depo is full " + "Cannot stock more than " + MAX_BAGGAGE + " kg of Baggage";
            }
            inventory.put(resource, inventory.getOrDefault(resource, 0) + amount);
            this.budget -= totalCost;
            return "Purchased " + amount + ((resource.equals("Fuel")) ? "L " :" ") + resource;
        }else{
            return("You dont have enough money");
        }
    }



    
}
