package trafficsim;

/**
 * An urban street, which can be closed to heavy vehicles.
 *
 * @author [MY NAME]
 */
public class UrbanStreet extends Road {

    private boolean closedToHeavy;

    /**
     * Creates an urban street.
     *
     * @param code       the road code
     * @param name       the road name
     * @param start      the start intersection
     * @param end        the end intersection
     * @param length     the length in meters
     * @param speedLimit the speed limit in km/h
     */
    public UrbanStreet(String code, String name, Intersection start, Intersection end,
                       double length, double speedLimit) {
        super(code, name, start, end, length, speedLimit);
        // TODO
    }

    /**
     * Closes this street to heavy vehicles.
     */
    public void closeToHeavy() {
        // TODO: closedToHeavy = true
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * A vehicle is allowed on this street unless it is heavy and the street is
     * closed to heavy vehicles.
     *
     * @param v the vehicle
     * @return false if closed and v.isHeavy()
     */
    @Override
    public boolean isAllowed(Vehicle v) {
        // TODO: false if closed and v.isHeavy()
        throw new UnsupportedOperationException("TODO");
    }
}
