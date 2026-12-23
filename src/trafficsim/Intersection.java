package trafficsim;

import java.util.ArrayList;
import java.util.List;

/**
 * An intersection: roads arrive on it in the order in which they are added,
 * which is the order in which they are examined when vehicles cross.
 *
 * @author [MY NAME]
 */
public abstract class Intersection {

    private String code;
    private String name;
    private List<Road> incomingRoads = new ArrayList<>();

    /**
     * Creates an intersection.
     *
     * @param code the intersection code (e.g. L)
     * @param name the intersection name
     */
    protected Intersection(String code, String name) {
        // TODO: store code and name
    }

    /**
     * Adds an incoming road to this intersection.
     *
     * @param r the road to add
     */
    public void addIncomingRoad(Road r) {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Says whether the vehicle at the head of the given road's queue can cross
     * this intersection.
     *
     * @param from the road the vehicle arrives from
     * @return true if the head of from's queue can cross
     */
    public abstract boolean canCross(Road from);

    /**
     * Step d: for each incoming road, the vehicle at the head of its queue
     * crosses if it is an emergency or canCross(road); at most one vehicle per
     * road.
     *
     * @param time the current simulation time (in seconds)
     */
    public void crossVehicles(int time) {
        // TODO: step d: for each incoming road, the head crosses if it is an emergency or canCross(road); at most one per road
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Updates the lights of this intersection.
     */
    public void updateLights() {
        // TODO: nothing here
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Gives the traffic light that controls the given incoming road.
     *
     * @param r the incoming road
     * @return the light controlling r, or null here
     */
    public TrafficLight lightFor(Road r) {
        // TODO: null here
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Resets this intersection to time 0.
     */
    public void reset() {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * @return the intersection code
     */
    public String getCode() {
        // TODO: return code
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * @return the intersection name
     */
    public String getName() {
        // TODO: return name
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * @return the incoming roads, in order of addition (= order examined)
     */
    public List<Road> getIncomingRoads() {
        // TODO: return incomingRoads
        throw new UnsupportedOperationException("TODO");
    }
}
