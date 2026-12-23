package trafficsim;

import java.util.ArrayList;
import java.util.List;

/**
 * The placement of the enforcement units on the network.
 *
 * @author [PARTNER NAME]
 */
public class Placement {

    private List<EnforcementUnit> units = new ArrayList<>();

    /**
     * Adds an enforcement officer to the placement.
     *
     * @param o the officer to add
     */
    public void addOfficer(EnforcementOfficer o) {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Adds a radar to the placement.
     *
     * @param radar the radar to add
     */
    public void addRadar(Radar radar) {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Adds a camera to the placement.
     *
     * @param c the camera to add
     * @throws InvalidPlacementException if the camera has no light
     */
    public void addCamera(RedLightCamera c) throws InvalidPlacementException {
        // TODO: c has no light
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * @return the enforcement units of the placement
     */
    public List<EnforcementUnit> getUnits() {
        // TODO: return units
        throw new UnsupportedOperationException("TODO");
    }
}
