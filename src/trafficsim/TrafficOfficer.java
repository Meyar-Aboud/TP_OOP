package trafficsim;

import java.util.List;
import java.util.ListIterator;

/**
 * A traffic officer who, at a controlled intersection, authorizes one vehicle
 * to cross each second.
 *
 * @author Aboud
 */
public class TrafficOfficer extends PoliceOfficer {

    /**
     * Creates a traffic officer.
     */
    public TrafficOfficer(String badge, String name) {
        super(badge, name);
    }

    /**
     * Chooses the vehicle to authorize to cross among the heads of the given
     * incoming roads' queues: the earliest arrival; in case of a tie, the road
     * examined first.
     */
    public Vehicle authorize(List<Road> incoming) {
    ListIterator<Road> it = incoming.listIterator();
    Vehicle chosen = null;
    int chosen_time = -1;

    while (it.hasNext()) {
        Road r = it.next();

        if (!r.getQueue().isEmpty()
                && (chosen_time == -1
                || chosen_time > r.getQueue().peek().getArrivalTime())) {

            chosen = r.getQueue().peek();
            chosen_time = chosen.getArrivalTime();
        }
    }

    return chosen;
}
}
