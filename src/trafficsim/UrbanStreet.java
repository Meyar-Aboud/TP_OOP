package trafficsim;

/**
 * @author Aboud
 */
public class UrbanStreet extends Road {

    private boolean closedToHeavy = false;

    public UrbanStreet(String code, String name, Intersection start, Intersection end,
            double length, double speedLimit) {
        super(code, name, start, end, length, speedLimit);
    }

    /**
     * Closes this street to heavy vehicles.
     */
    public void closeToHeavy() {
        this.closedToHeavy = true;
    }

    /**
     * A vehicle is allowed on this street unless it is heavy and the street is
     * closed to heavy vehicles.
     */
    @Override
    public boolean isAllowed(Vehicle v) {
        return !(v.isHeavy() && closedToHeavy);
    }
}