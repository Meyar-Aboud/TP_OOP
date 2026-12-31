package trafficsim;

/**
 * An intersection controlled by a traffic officer: each second the officer
 * authorizes one waiting vehicle, which then crosses.
 *
 * @author Aboud
 */
public class OfficerIntersection extends Intersection {

    private TrafficOfficer officer;
    private Vehicle authorized;

    /**
     * Creates an officer-controlled intersection.
     */
    public OfficerIntersection( String name, TrafficOfficer officer) {
        super( name);
        this.officer=officer;
    }

    /**
     * Authorizes the vehicle to cross this second, then crosses as usual.
     */
    @Override
    public void crossVehicles() {
        authorized=officer.authorize(getIncomingRoads());
        super.crossVehicles();
    }

    /**
     * The vehicle at the head of the given road's queue can cross only if it is
     * this second's authorized vehicle.
     */
    @Override
    public boolean canCross(Road from) {
        return from.getQueue().peek() == authorized;
    }
}
