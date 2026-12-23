package trafficsim;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/**
 * A road of the network, with the vehicles still driving on it (in order of
 * entry) and the queue of vehicles waiting at its end (FIFO).
 *
 * @author [MY NAME]
 */
public abstract class Road {

    private String code;
    private String name;
    private double length;
    private double speedLimit;
    private Intersection start;
    private Intersection end;
    private List<Vehicle> vehicles = new ArrayList<>();
    private LinkedList<Vehicle> queue = new LinkedList<>();
    private List<Vehicle> movedThisSecond = new ArrayList<>();
    private List<Vehicle> crossedThisSecond = new ArrayList<>();

    /**
     * Creates a road.
     *
     * @param code       the road code (e.g. R1)
     * @param name       the road name
     * @param start      the start intersection
     * @param end        the end intersection
     * @param length     the length in meters
     * @param speedLimit the speed limit in km/h
     */
    protected Road(String code, String name, Intersection start, Intersection end,
                   double length, double speedLimit) {
        // TODO: store code, name, length, speedLimit, start, end
    }

    /**
     * Says whether a vehicle is allowed to be on this road.
     *
     * @param v the vehicle
     * @return true if the vehicle is allowed on this road
     */
    public abstract boolean isAllowed(Vehicle v);

    /**
     * Adds a vehicle to the waiting queue at the end of the road: FIFO; an
     * emergency vehicle goes ahead of ordinary vehicles, behind waiting
     * emergencies.
     *
     * @param v the vehicle to queue
     */
    public void enterQueue(Vehicle v) {
        // TODO: FIFO; an emergency goes ahead of ordinary vehicles, behind waiting emergencies
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Displays the vehicles on this road, driving and waiting, with their
     * position and speed.
     */
    public void displayVehicles() {
        // TODO: driving and waiting, with position and speed
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Clears this road's per-second lists.
     */
    public void startSecond() {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Resets this road to time 0.
     */
    public void reset() {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * @return the road code
     */
    public String getCode() {
        // TODO: return code
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * @return the road name
     */
    public String getName() {
        // TODO: return name
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * @return the length in meters
     */
    public double getLength() {
        // TODO: return length
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * @return the speed limit in km/h
     */
    public double getSpeedLimit() {
        // TODO: return speedLimit
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * @return the start intersection
     */
    public Intersection getStart() {
        // TODO: return start
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * @return the end intersection
     */
    public Intersection getEnd() {
        // TODO: return end
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * @return the vehicles still driving on this road, in order of entry
     */
    public List<Vehicle> getVehicles() {
        // TODO: return vehicles
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * @return the queue of vehicles waiting at the end of this road
     */
    public LinkedList<Vehicle> getQueue() {
        // TODO: return queue
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * @return the vehicles that moved on this road this second (read by enforcement units)
     */
    public List<Vehicle> getMovedThisSecond() {
        // TODO: return movedThisSecond
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * @return the vehicles that crossed this road's end this second (read by enforcement units)
     */
    public List<Vehicle> getCrossedThisSecond() {
        // TODO: return crossedThisSecond
        throw new UnsupportedOperationException("TODO");
    }
}
