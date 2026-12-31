package trafficsim;

import java.util.List;

/**

 * @author Benagoune Kinane El Anis
 */
public class PrivateVehicle extends Vehicle {

    public PrivateVehicle(String registration, double maxSpeed, double usualSpeed,
            boolean runsRedLights, List<Road> itinerary) {
        super(registration, maxSpeed, usualSpeed, runsRedLights, itinerary);
    }

    @Override
    public double legalSpeed(Road r) {
        return r.getSpeedLimit();
    }

    public int get_priority() {
        return 0;
    }
}