package trafficsim;

/**
 * An intersection controlled by a traffic officer: each second the officer
 * authorizes one waiting vehicle, which then crosses.
 *
 * @author [MY NAME]
 */
public class OfficerIntersection extends Intersection {

    private TrafficOfficer officer;
    private Vehicle authorized;

    /**
     * Creates an officer-controlled intersection.
     *
     * @param code    the intersection code
     * @param name    the intersection name
     * @param officer the traffic officer controlling it
     */
    public OfficerIntersection(String code, String name, TrafficOfficer officer) {
        super(code, name);
        // TODO: store officer
    }

    /**
     * Authorizes the vehicle to cross this second, then crosses as usual.
     *
     * @param time the current simulation time (in seconds)
     */
    @Override
    public void crossVehicles(int time) {
        // TODO: authorized = officer.authorize(incoming roads), then super
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * The vehicle at the head of the given road's queue can cross only if it is
     * this second's authorized vehicle.
     *
     * @param from the road the vehicle arrives from
     * @return head of from is the authorized vehicle
     */
    @Override
    public boolean canCross(Road from) {
        // TODO: head of from is the authorized vehicle
        throw new UnsupportedOperationException("TODO");
    }
}
