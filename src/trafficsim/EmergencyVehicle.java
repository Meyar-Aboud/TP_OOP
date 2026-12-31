package trafficsim;

import java.util.List;

/**
 
 *
 * @author Benagoune Kinane El Anis
 */
public class EmergencyVehicle extends Vehicle {

    public EmergencyVehicle(String registration, double maxSpeed, double usualSpeed,
            boolean runsRedLights, List<Road> itinerary) {
        super(registration, maxSpeed, usualSpeed, runsRedLights, itinerary);
    }

    @Override
    public double legalSpeed(Road r) {
        return r.getSpeedLimit() * 1.3;
    }

    @Override
    public boolean isEmergency() {
        return true;
    }

    public int get_priority() {
        return 1;
    }

    @Override
    public void commit(Road r, OffenceType t) {
        
    }
}