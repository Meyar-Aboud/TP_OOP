package trafficsim;

/**
 * A reported offence: a committed offence as detected and reported by an
 * enforcement unit.
 *
 * @author [PARTNER NAME]
 */
public class Offence {

    private Vehicle vehicle;
    private Road road;
    private int time;
    private OffenceType type;
    private EnforcementUnit author;
    private double measuredSpeed;

    /**
     * Creates a reported offence.
     *
     * @param vehicle the vehicle that committed the offence
     * @param road    the road concerned
     * @param time    the simulation time (in seconds) when it was reported
     * @param type    the type of the offence
     * @param author  the enforcement unit that reported it
     */
    public Offence(Vehicle vehicle, Road road, int time, OffenceType type,
                   EnforcementUnit author) {
        // TODO: store vehicle, road, time, type, author
    }

    /**
     * Creates a reported speeding offence with a measured speed.
     *
     * @param vehicle       the vehicle that committed the offence
     * @param road          the road concerned
     * @param time          the simulation time (in seconds) when it was reported
     * @param type          the type of the offence
     * @param author        the enforcement unit that reported it
     * @param measuredSpeed the speed measured, in km/h
     */
    public Offence(Vehicle vehicle, Road road, int time, OffenceType type,
                   EnforcementUnit author, double measuredSpeed) {
        // TODO: store vehicle, road, time, type, author, measuredSpeed (speeding)
    }

    /**
     * @return e.g. "8 | V1 | R1 | SPEEDING | Radar R1 at 155 m | 72.0 km/h"
     */
    @Override
    public String toString() {
        // TODO: 8 | V1 | R1 | SPEEDING | Radar R1 at 155 m | 72.0 km/h
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * @return the vehicle that committed the offence
     */
    public Vehicle getVehicle() {
        // TODO: return vehicle
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * @return the road concerned
     */
    public Road getRoad() {
        // TODO: return road
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * @return the simulation time (in seconds) when it was reported
     */
    public int getTime() {
        // TODO: return time
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * @return the type of the offence
     */
    public OffenceType getType() {
        // TODO: return type
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * @return the enforcement unit that reported it
     */
    public EnforcementUnit getAuthor() {
        // TODO: return author
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * @return the measured speed in km/h (speeding offences)
     */
    public double getMeasuredSpeed() {
        // TODO: return measuredSpeed
        throw new UnsupportedOperationException("TODO");
    }
}
