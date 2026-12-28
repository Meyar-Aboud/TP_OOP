package trafficsim;

import java.util.List;

/**
 * An ordinary private vehicle.
 *
 * @author [PARTNER NAME]
 */
public class PrivateVehicle extends Vehicle {

    /**
     * Creates a private vehicle.
     *
     * @param registration  the registration
     * @param maxSpeed      the max speed in km/h
     * @param usualSpeed    the usual speed in km/h
     * @param runsRedLights true if the vehicle runs red lights
     * @param itinerary     the list of roads the vehicle will follow
     */
    public PrivateVehicle(String registration, double maxSpeed, double usualSpeed,
            boolean runsRedLights, List<Road> itinerary) {
        super(registration, maxSpeed, usualSpeed, runsRedLights, itinerary);
        // TODO
    }

    /**
     * The legal speed of a private vehicle is the road's speed limit.
     *
     * @param r the road
     * @return the speed limit x 1
     */
    @Override
    public double legalSpeed(Road r) {
        // TODO: limit x 1
        throw new UnsupportedOperationException("TODO");
    }

    public int get_priority() {
        return 0;
    }
}
