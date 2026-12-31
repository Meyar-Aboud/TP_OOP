package trafficsim;

import java.util.List;

/**
 * A heavy vehicle.
 *
 * @author Benagoune Kinane El Anis
 */
public class HeavyVehicle extends Vehicle {

    public HeavyVehicle(String registration, double maxSpeed, double usualSpeed,
            boolean runsRedLights, List<Road> itinerary) {
        super(registration, maxSpeed, usualSpeed, runsRedLights, itinerary);
    }

    @Override
    public double legalSpeed(Road r) {
        return r.getSpeedLimit() * 0.8;
    }

    @Override
    public boolean isHeavy() {
        return true;
    }

    public int get_priority() {
        return 0;
    }
}
