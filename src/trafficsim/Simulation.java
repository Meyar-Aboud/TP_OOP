package trafficsim;

import java.util.List;

/**
 * A traffic simulation: runs a district with a scenario and a placement of
 * enforcement units, second by second, until all vehicles left.
 *
 * @author [PARTNER NAME]
 */
public class Simulation {

    private District district;
    private Scenario scenario;
    private Placement placement;
    private OffenceRegister register;
    private int time;
    private int nextDeparture;

    /**
     * Creates a simulation.
     *
     * @param district  the district to simulate
     * @param scenario  the scenario: the vehicles in departure order
     * @param placement the placement of the enforcement units
     */
    public Simulation(District district, Scenario scenario, Placement placement) {
        // TODO: store district, scenario, placement; create the register
    }

    /**
     * Runs the simulation: at time 0 resets everything and starts with an
     * empty register, steps until all vehicles have left, then removes the
     * emergency offences.
     */
    public void run() {
        // TODO: time 0: reset everything, empty register; step() until all vehicles left; removeEmergency()
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * One simulation step: time++, per-second resets, a lights, b one
     * departure, c moves (iterate over a copy), d crossings, e detect.
     */
    public void step() {
        // TODO: time++, per-second resets, a lights, b one departure, c moves (iterate over a copy), d crossings, e detect
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * @return the number of committed offences (all vehicles, each road and type once)
     */
    public int countCommitted() {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * @return the number of reported committed offences divided by the number of committed offences; no division by zero
     */
    public double detectionRate() {
        // TODO: reported committed / committed; no division by zero
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * @return the lines for committed offences that were not reported, like "V1 | R5 | SPEEDING"
     */
    public List<String> unreported() {
        // TODO: lines like V1 | R5 | SPEEDING
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * @return the offence register of this simulation
     */
    public OffenceRegister getRegister() {
        // TODO: return register
        throw new UnsupportedOperationException("TODO");
    }
}
