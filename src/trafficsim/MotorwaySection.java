package trafficsim;

/**
 * A motorway section, where vehicles too slow to reach the minimum speed are
 * not allowed.
 *
 * @author [MY NAME]
 */
public class MotorwaySection extends Road {

    private double minSpeed;

    /**
     * Creates a motorway section.
     *
     * @param code       the road code
     * @param name       the road name
     * @param start      the start intersection
     * @param end        the end intersection
     * @param length     the length in meters
     * @param speedLimit the speed limit in km/h
     * @param minSpeed   the minimum speed in km/h
     */
    public MotorwaySection(String code, String name, Intersection start, Intersection end,
                           double length, double speedLimit, double minSpeed) {
        super(code, name, start, end, length, speedLimit);
        // TODO: store minSpeed
    }

    /**
     * A vehicle is allowed on this section only if its max speed or legal
     * speed here is at least the minimum speed.
     *
     * @param v the vehicle
     * @return false if max speed or legal speed here &lt; minSpeed
     */
    @Override
    public boolean isAllowed(Vehicle v) {
        // TODO: false if max speed or legal speed here < minSpeed
        throw new UnsupportedOperationException("TODO");
    }
}
