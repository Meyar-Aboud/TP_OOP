package trafficsim;

import java.util.List;

/**
 * A heavy vehicle (e.g. a truck), subject to a reduced legal speed and to the
 * closure of urban streets to heavy vehicles.
 *
 * @author [PARTNER NAME]
 */
public class HeavyVehicle extends Vehicle {

    /**
     * Creates a heavy vehicle.
     *
     * @param registration  the registration
     * @param maxSpeed      the max speed in km/h
     * @param usualSpeed    the usual speed in km/h
     * @param runsRedLights true if the vehicle runs red lights
     * @param itinerary     the list of roads the vehicle will follow
     */
    public HeavyVehicle(String registration, double maxSpeed, double usualSpeed,
                        boolean runsRedLights, List<Road> itinerary) {
        super(registration, maxSpeed, usualSpeed, runsRedLights, itinerary);
        // TODO
    }

    /**
     * The legal speed of a heavy vehicle is 80% of the road's speed limit.
     *
     * @param r the road
     * @return the speed limit x 0.8
     */
    @Override
    public double legalSpeed(Road r) {
        // TODO: limit x 0.8
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * @return true
     */
    @Override
    public boolean isHeavy() {
        // TODO: true
        throw new UnsupportedOperationException("TODO");
    }
    public int get_priority() {
        return 0;
    }
}
