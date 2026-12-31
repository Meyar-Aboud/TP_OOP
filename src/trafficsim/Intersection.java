package trafficsim;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/**
 * An intersection: roads arrive on it in the order in which they are added,
 * which is the order in which they are examined when vehicles cross.
 *
 * @author Aboud
 */
public abstract class Intersection {
    static int counter = 1;
    private String code;
    private String name;
    private List<Road> incomingRoads = new ArrayList<>();

    /**
     * Creates an intersection.
     * 
     */
    protected Intersection(String name) {
        this.code = "I" + counter;
        counter++;
        this.name = name;
    }

    /**
     * Adds an incoming road to this intersection.
     *
     */
    public void addIncomingRoad(Road r) {
        incomingRoads.add(r);
    }

    /**
     * Says whether the vehicle at the head of the given road's queue can cross
     * this intersection.
     */
    public abstract boolean canCross(Road from);

    /**
     * Step d: for each incoming road, the vehicle at the head of its queue
     * crosses if it is an emergency or canCross(road); at most one vehicle per
     * road.
     */
   public void crossVehicles(int time) {
    ListIterator<Road> it = incomingRoads.listIterator();

    while (it.hasNext()) {
        Road r = it.next();
        Vehicle v = r.getQueue().peek();

        if (v != null) {
            if (v.isEmergency() || canCross(r)) {
                v.cross();
            }
        }
    }
}

    /**
     * Updates the lights of this intersection.
     */
    public void updateLights() {
    }

    /**
     * Gives the traffic light that controls the given incoming road.
     *
     */
    public TrafficLight lightFor(Road r) {
        return null;
    }

    /**
     * Resets this intersection to time 0.
     */
    public void reset() {
    }

    /**
     * return the intersection code
     */
    public String getCode() {
        return code;
    }

    /**
     * return the intersection name
     */
    public String getName() {
        return name;
    }

    /**
     * return the incoming roads, in order of addition (= order examined)
     */
    public List<Road> getIncomingRoads() {
        return incomingRoads;
    }
}
