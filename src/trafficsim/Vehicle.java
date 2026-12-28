package trafficsim;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * A vehicle that follows an itinerary of roads through the district, moving
 * second by second, and keeps track of the offences it commits.
 *
 * @author [PARTNER NAME]
 */
public abstract class Vehicle {

    private String registration;
    private double maxSpeed;
    private double usualSpeed;
    private boolean runsRedLights;
    private List<Road> itinerary;
    private Road currentRoad;
    private int roadIndex;
    private double position;
    private Map<Road, Set<OffenceType>> committedOffences = new LinkedHashMap<>();
    private double previousPosition;
    private double newPosition;
    private double actualSpeed;
    private int arrivalTime;
    private boolean left;

    /**
     * Creates a vehicle.
     *
     * @param registration  the registration (e.g. V1)
     * @param maxSpeed      the max speed in km/h
     * @param usualSpeed    the usual speed in km/h
     * @param runsRedLights true if the vehicle runs red lights
     * @param itinerary     the list of roads the vehicle will follow
     */
    protected Vehicle(String registration, double maxSpeed, double usualSpeed,
                      boolean runsRedLights, List<Road> itinerary) {
        // TODO: store registration, maxSpeed, usualSpeed, runsRedLights, itinerary
    }

    /**
     * Gives the legal speed of this vehicle on the given road.
     *
     * @param r the road
     * @return the legal speed in km/h
     */
    public abstract double legalSpeed(Road r);
    public abstract int get_priority();
    public void display_in_road(){
        System.out.println("Vehicle : "+this.registration+ "Current speed : "+ this.actualSpeed + " current position : "+this.position);
    }
    /**
     * @return false here
     */
    public boolean isHeavy() {
        // TODO: false here
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * @return false here
     */
    public boolean isEmergency() {
        // TODO: false here
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Records a committed offence, at most once per road and per type.
     *
     * @param r the road on which the offence is committed
     * @param t the type of offence
     */
    public void commit(Road r, OffenceType t) {
        // TODO: record once per road and per type
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Makes the vehicle depart from position 0 of its first road, committing a
     * PROHIBITED_ROAD offence if the road does not allow it.
     *
     * @author [MY NAME]
     */
    public void depart() {
        // TODO: position 0 of first road; commit PROHIBITED_ROAD if not allowed
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Step c: the vehicle moves by usualSpeed * 1000 / 3600 meters, stops at
     * the end of the road, is added to the road's movedThisSecond list, commits
     * SPEEDING according to its actual speed; at the end it leaves the district
     * or records its arrival time and enters the queue.
     *
     * @param time the current simulation time (in seconds)
     * @author [MY NAME]
     */
    public void move(int time) {
        // TODO: step c: usualSpeed*1000/3600 m, stop at the end; add to movedThisSecond; commit SPEEDING on actual speed; at the end leave the district, or record arrival time and enter the queue
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Step d: the vehicle leaves the queue, is added to the road's
     * crossedThisSecond list and is placed at position 0 of the next road,
     * committing a PROHIBITED_ROAD offence if that road does not allow it.
     *
     * @author [MY NAME]
     */
    public void cross() {
        // TODO: step d: leave queue, add to crossedThisSecond, position 0 of next road; commit PROHIBITED_ROAD if not allowed
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Says whether the vehicle passed the given position during this second's
     * move.
     *
     * @param p the position in meters
     * @return previousPosition &lt;= p &lt;= newPosition
     */
    public boolean hasPassed(double p) {
        // TODO: previousPosition <= p <= newPosition
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Prepares this vehicle for a new second.
     */
    public void startSecond() {
        // TODO: actualSpeed = 0
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Resets this vehicle to time 0.
     */
    public void reset() {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * @return the registration
     */
    public String getRegistration() {
        // TODO: return registration
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * @return the max speed in km/h
     */
    public double getMaxSpeed() {
        // TODO: return maxSpeed
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * @return the usual speed in km/h
     */
    public double getUsualSpeed() {
        // TODO: return usualSpeed
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * @return true if the vehicle runs red lights
     */
    public boolean isRunsRedLights() {
        // TODO: return runsRedLights
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * @return the itinerary, the list of roads the vehicle follows
     */
    public List<Road> getItinerary() {
        // TODO: return itinerary
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * @return the road the vehicle is currently on
     */
    public Road getCurrentRoad() {
        // TODO: return currentRoad
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * @return the position in meters on the current road
     */
    public double getPosition() {
        // TODO: return position
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * @return the actual speed in km/h during this second's move
     */
    public double getActualSpeed() {
        // TODO: return actualSpeed
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * @return the time (in seconds) the vehicle arrived at the end of its last road
     */
    public int getArrivalTime() {
        // TODO: return arrivalTime
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * @return the committed offences, by road and by type (each road and type once)
     */
    public Map<Road, Set<OffenceType>> getCommittedOffences() {
        // TODO: return committedOffences
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * @return true if the vehicle left the district
     */
    public boolean isLeft() {
        // TODO: return left
        throw new UnsupportedOperationException("TODO");
    }
}
