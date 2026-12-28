package trafficsim;

import java.util.List;

/**
 * An emergency vehicle, allowed to exceed the speed limit, to run red lights
 * and to cross in front of others; it commits no offence.
 *
 * @author [PARTNER NAME]
 */
public class EmergencyVehicle extends Vehicle {

    /**
     * Creates an emergency vehicle.
     *
     * @param registration  the registration
     * @param maxSpeed      the max speed in km/h
     * @param usualSpeed    the usual speed in km/h
     * @param runsRedLights true if the vehicle runs red lights
     * @param itinerary     the list of roads the vehicle will follow
     */
    public EmergencyVehicle(String registration, double maxSpeed, double usualSpeed,
            boolean runsRedLights, List<Road> itinerary) {
        super(registration, maxSpeed, usualSpeed, runsRedLights, itinerary);
        // TODO
    }

    /**
     * The legal speed of an emergency vehicle is 130% of the road's speed limit.
     *
     * @param r the road
     * @return the speed limit x 1.3
     */
    @Override
    public double legalSpeed(Road r) {
        // TODO: limit x 1.3
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * @return true
     */
    @Override
    public boolean isEmergency() {
        // TODO: true
        throw new UnsupportedOperationException("TODO");
    }

    public int get_priority() {
        return 1;
    }

    /**
     * An emergency vehicle commits no offence.
     *
     * @param r the road
     * @param t the type of offence
     */
    @Override
    public void commit(Road r, OffenceType t) {
        // TODO: does nothing
        throw new UnsupportedOperationException("TODO");
    }
}
