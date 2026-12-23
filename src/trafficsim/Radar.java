package trafficsim;

/**
 * A speed radar placed at a fixed position on a road: reports vehicles that
 * pass it exceeding the legal speed by more than its tolerance, including
 * emergency vehicles.
 *
 * @author [PARTNER NAME]
 */
public class Radar implements EnforcementUnit {

    private Road road;
    private double position;
    private double tolerance;

    /**
     * Creates a radar.
     *
     * @param road      the road the radar is on
     * @param position  the position in meters on the road
     * @param tolerance the speed tolerance in km/h
     */
    public Radar(Road road, double position, double tolerance) {
        // TODO: store road, position, tolerance
    }

    /**
     * Reports, for every vehicle that passed this radar's position this second,
     * those whose actual speed exceeds the legal speed on the road by more
     * than the tolerance (emergencies too).
     *
     * @param time the current simulation time (in seconds)
     * @param r    the offence register to report into
     */
    @Override
    public void detect(int time, OffenceRegister r) {
        // TODO: passed, and actualSpeed > legalSpeed + tolerance (emergencies too)
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * @return a description, e.g. "Radar R1 at 155 m"
     */
    @Override
    public String description() {
        // TODO: e.g. Radar R1 at 155 m
        throw new UnsupportedOperationException("TODO");
    }
}
