package trafficsim;

import java.util.ArrayList;
import java.util.List;

/**
 * The register of all offences reported during a simulation, in the order in
 * which they were reported.
 *
 * @author [PARTNER NAME]
 */
public class OffenceRegister {

    private List<Offence> offences = new ArrayList<>();

    /**
     * Adds a reported offence.
     *
     * @param o the offence to add
     */
    public void add(Offence o) {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * @param v the vehicle
     * @return the offences committed by the given vehicle, in order reported
     */
    public List<Offence> byVehicle(Vehicle v) {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * @param t the type
     * @return the offences of the given type, in order reported
     */
    public List<Offence> byType(OffenceType t) {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * @param u the enforcement unit
     * @return the number of offences reported by the given enforcement unit
     */
    public int countBy(EnforcementUnit u) {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * @return the number of offences in this register
     */
    public int size() {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Says whether the given committed offence was reported.
     *
     * @param v the vehicle
     * @param r the road
     * @param t the type
     * @return true if an offence of that vehicle, road and type is registered
     */
    public boolean contains(Vehicle v, Road r, OffenceType t) {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Removes the offences of emergency vehicles from this register.
     */
    public void removeEmergency() {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * @return the offences, in order reported
     */
    public List<Offence> getOffences() {
        // TODO: return offences
        throw new UnsupportedOperationException("TODO");
    }
}
