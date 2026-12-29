
package trafficsim;
 
import java.util.ArrayList;
import java.util.List;
 

public class Scenario {
 
    private List<Vehicle> vehicles = new ArrayList<>();
 
   
    public void addVehicle(Vehicle v) throws InvalidItineraryException, InvalidSpeedException {
        if (v.getUsualSpeed() <= 0 || v.getUsualSpeed() > v.getMaxSpeed()) {
            throw new InvalidSpeedException("Invalid usual speed: " + v.getRegistration());
        }
        List<Road> itinerary = v.getItinerary();
        for (int i = 1; i < itinerary.size(); i++) {
            Road previous = itinerary.get(i - 1);
            Road next = itinerary.get(i);
            if (previous.getEnd() != next.getStart()) {
                throw new InvalidItineraryException(
                        "Itinerary not continuous: " + v.getRegistration());
            }
        }
        vehicles.add(v);
    }
 
    
    public List<Vehicle> getVehicles() {
        return vehicles;
    }
}