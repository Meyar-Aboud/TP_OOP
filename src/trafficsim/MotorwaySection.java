package trafficsim;

/**
 * A motorway section, where vehicles too slow to reach the minimum speed are
 * not allowed.
 *
 * @author Aboud;
 */
public class MotorwaySection extends Road {

    private double minSpeed;

    /**
     * Creates a motorway section.
     * 
     */
  public MotorwaySection(String code, String name, Intersection start, Intersection end,
        double length, double speedLimit, double minSpeed) {
    super(code, name, start, end, length, speedLimit);
    this.minSpeed = minSpeed;
}
    /**
     * A vehicle is allowed on this section only if its max speed or legal
     * speed here is at least the minimum speed.
     * 
     */
    @Override
    public boolean isAllowed(Vehicle v) {
        return !(v.getMaxSpeed() < minSpeed || v.legalSpeed(this) < minSpeed);
    }
}
