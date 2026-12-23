package trafficsim;

/**
 * An enforcement unit that detects offences during a simulation and reports
 * them to an offence register.
 *
 * @author [PARTNER NAME]
 */
public interface EnforcementUnit {

    /**
     * Detects offences at the given time and reports them to the register.
     *
     * @param time the current simulation time (in seconds)
     * @param r    the offence register to report into
     */
    void detect(int time, OffenceRegister r);

    /**
     * @return a textual description of this unit, shown with its offences
     */
    String description();
}
