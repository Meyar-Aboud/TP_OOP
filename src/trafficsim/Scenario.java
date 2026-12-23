package trafficsim;

import java.util.ArrayList;
import java.util.List;

/**
 * A scenario: the vehicles that will take part in the simulation, in departure
 * order.
 *
 * @author [PARTNER NAME]
 */
public class Scenario {

    private List<Vehicle> vehicles = new ArrayList<>();

    /**
     * Adds a vehicle to the scenario: its itinerary must be continuous and its
     * speed must satisfy 0 &lt; usualSpeed &lt;= maxSpeed.
     *
     * @param v the vehicle to add
     * @throws InvalidItineraryException if the itinerary is not continuous
     * @throws InvalidSpeedException     if the speed is not valid
     */
    public void addVehicle(Vehicle v) throws InvalidItineraryException, InvalidSpeedException {
        // TODO: itinerary must be continuous; 0 < usualSpeed <= maxSpeed
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * @return the vehicles of the scenario, in departure order
     */
    public List<Vehicle> getVehicles() {
        // TODO: return vehicles
        throw new UnsupportedOperationException("TODO");
    }
}
