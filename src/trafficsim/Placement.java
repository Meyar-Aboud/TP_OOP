package trafficsim;

import java.util.ArrayList;
import java.util.List;

/**
 * The enforcement units placed in the district.
 *
 * @author Benagoune Kinane El Anis
 */
public class Placement {

    private List<EnforcementUnit> units = new ArrayList<>();

    public void addOfficer(EnforcementOfficer o) {
        units.add(o);
    }

    public void addRadar(Radar radar) {
        units.add(radar);
    }

    public void addCamera(RedLightCamera c) throws InvalidPlacementException {
        if (c.getLight() == null) {
            throw new InvalidPlacementException(
                    "No traffic light at the end of " + c.getRoad().getCode());
        }
        units.add(c);
    }

    public List<EnforcementUnit> getUnits() {
        return units;
    }
}