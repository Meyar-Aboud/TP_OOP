package trafficsim;

import java.util.List;

/**
 * A traffic officer who, at a controlled intersection, authorizes one vehicle
 * to cross each second.
 *
 * @author [MY NAME]
 */
public class TrafficOfficer extends PoliceOfficer {

    /**
     * Creates a traffic officer.
     *
     * @param badge the badge number
     * @param name  the name
     */
    public TrafficOfficer(String badge, String name) {
        super(badge, name);
        // TODO
    }

    /**
     * Chooses the vehicle to authorize to cross among the heads of the given
     * incoming roads' queues: the earliest arrival; in case of a tie, the road
     * examined first.
     *
     * @param incoming the incoming roads of the intersection, in examination order
     * @return the vehicle to authorize, or null if none is waiting
     */
    public Vehicle authorize(List<Road> incoming) {
        // TODO: among queue heads: earliest arrival; tie: road examined first
        throw new UnsupportedOperationException("TODO");
    }
}
