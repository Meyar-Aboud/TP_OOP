package trafficsim;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;

/**
 * A road of the network, with the vehicles still driving on it (in order of
 * entry) and the queue of vehicles waiting at its end (FIFO).
 *
 * @author [MY NAME]
 */
public abstract class Road {
    static int index = 0;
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
    protected Road(String name, Intersection start, Intersection end,
            double length, double speedLimit) {
        this.code = "R" + index;
        index++;
        this.name = name;
        this.length = length;
        this.start = start;
        this.end = end;
        this.speedLimit = speedLimit;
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
        ListIterator<Vehicle> it = queue.listIterator();
        if (v.get_priority() == 1) {
            while (it.hasNext()) {
                Vehicle r = it.next();
                if (r.get_priority() == 0) {
                    it.previous();
                    break;
                }
            }
            it.add(v);
            return;
        }
        queue.addLast(v);
        return;
    }

    /**
     * Displays the vehicles on this road, driving and waiting, with their
     * position and speed.
     */
    public void displayVehicles() {
        ListIterator<Vehicle> it = vehicles.listIterator();
        System.out.println("Driving in this Road");
        while (it.hasNext()) {
            Vehicle v = it.next();
            v.display_in_road();
        }
        System.out.println("Waiting at the end of this Road");
        it = queue.listIterator();
        while (it.hasNext()) {
            Vehicle v = it.next();
            v.display_in_road();
        }
    }

    /**
     * Clears this road's per-second lists.
     */
    public void startSecond() {
        movedThisSecond.clear();
        crossedThisSecond.clear();
    }

    /**
     * Resets this road to time 0.
     */
    public void reset() {
        movedThisSecond.clear();
        crossedThisSecond.clear();
        queue.clear();
        vehicles.clear();
    }

    /**
     * @return the road code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return the road name
     */
    public String getName() {
        return name;
    }

    /**
     * @return the length in meters
     */
    public double getLength() {
        return length;
    }

    /**
     * @return the speed limit in km/h
     */
    public double getSpeedLimit() {
        return speedLimit;
    }

    /**
     * @return the start intersection
     */
    public Intersection getStart() {
        return start;
    }

    /**
     * @return the end intersection
     */
    public Intersection getEnd() {
        return end;
    }

    /**
     * @return the vehicles still driving on this road, in order of entry
     */
    public List<Vehicle> getVehicles() {
        return vehicles;
    }

    /**
     * @return the queue of vehicles waiting at the end of this road
     */
    public LinkedList<Vehicle> getQueue() {
        return queue;
    }

    /**
     * @return the vehicles that moved on this road this second (read by enforcement
     *         units)
     */
    public List<Vehicle> getMovedThisSecond() {
        return movedThisSecond;
    }

    /**
     * @return the vehicles that crossed this road's end this second (read by
     *         enforcement units)
     */
    public List<Vehicle> getCrossedThisSecond() {
        return crossedThisSecond;
    }
}
