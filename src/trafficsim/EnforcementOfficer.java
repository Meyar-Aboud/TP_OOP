package trafficsim;

/**
 * An enforcement officer placed at a fixed position on a road: reports
 * speeding (without tolerance) and prohibited-road offences of the vehicles
 * that pass him this second.
 *
 * @author [PARTNER NAME]
 */
public class EnforcementOfficer extends PoliceOfficer implements EnforcementUnit {

    private Road road;
    private double position;

    /**
     * Creates an enforcement officer.
     *
     * @param badge    the badge number
     * @param name     the name
     * @param road     the road the officer is on
     * @param position the position in meters on the road
     */
    public EnforcementOfficer(String badge, String name, Road road, double position) {
        super(badge, name);
        // TODO: store road and position
    }

    /**
     * Reports, for every vehicle of this road's movedThisSecond list that
     * passed the officer's position: speeding (no tolerance) and prohibited
     * road. Emergency vehicles are never reported.
     *
     * @param time the current simulation time (in seconds)
     * @param r    the offence register to report into
     */
    @Override
    public void detect(int time, OffenceRegister r) {
        // TODO: vehicles in road.movedThisSecond that passed; speeding (no tolerance) and prohibited road; never emergencies
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * @return a description, e.g. "Officer Benali (R4 at 100 m)"
     */
    @Override
    public String description() {
        // TODO: e.g. Officer Benali (R4 at 100 m)
        throw new UnsupportedOperationException("TODO");
    }
}
