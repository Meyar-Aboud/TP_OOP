package trafficsim;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.HashSet;

/**

 * @author Benagoune Kinane El Anis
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

   
    protected Vehicle(String registration, double maxSpeed, double usualSpeed,
            boolean runsRedLights, List<Road> itinerary) {

        this.registration = registration;
        this.maxSpeed = maxSpeed;
        this.usualSpeed = usualSpeed;
        this.runsRedLights = runsRedLights;
        this.itinerary = itinerary;
        arrivalTime = -1;
    }

   
    public abstract double legalSpeed(Road r);

    public abstract int get_priority();

    public void display_in_road() {
        System.out.println("Vehicle : " + this.registration
                + " Current speed : " + this.actualSpeed
                + " Current position : " + this.position);
    }

   
    public boolean isHeavy() {
        return false;
    }

   
    public boolean isEmergency() {
        return false;
    }

   
  public void commit(Road r, OffenceType t) {
    Set<OffenceType> types = committedOffences.get(r);
    if (types == null) {
        types = new HashSet<>();
        committedOffences.put(r, types);
    }
    types.add(t);
}

    /**
     * Makes the vehicle depart from position 0 of its first road, committing a
     * PROHIBITED_ROAD offence if the road does not allow it.
     *
     * @author Aboud
     */
    public void depart() {
        roadIndex = 0;
        position = 0;
        currentRoad = itinerary.get(roadIndex);
        currentRoad.getVehicles().add(this);

        if (!itinerary.get(roadIndex).isAllowed(this)) {
            commit(itinerary.get(roadIndex), OffenceType.PROHIBITED_ROAD);
        }
    }

    /**
     * Move the vehicle one second.
     *
     * @author Aboud
     */
    public void move(int time) {

        this.previousPosition = position;
        this.position = position + usualSpeed / 3.6;

        if (position >= currentRoad.getLength()) {

            currentRoad.getVehicles().remove(this);
            position = currentRoad.getLength();

            if (currentRoad == itinerary.getLast()) {
                left = true;
            } else {
                currentRoad.enterQueue(this);
                arrivalTime = time;
            }
        }

        this.newPosition = position;
        this.actualSpeed = (newPosition - previousPosition) * 3.6;

        
        this.actualSpeed = Math.round(this.actualSpeed * 1000) / 1000.0;

        if (actualSpeed > legalSpeed(currentRoad)) {
            commit(currentRoad, OffenceType.SPEEDING);
        }

        this.currentRoad.getMovedThisSecond().add(this);
    }

    /**
     * Step d: the vehicle leaves the queue, is added to the road's
     * crossedThisSecond list and is placed at position 0 of the next road,
     * committing a PROHIBITED_ROAD offence if that road does not allow it.
     *
     * @author Aboud
     */
    public void cross() {
        currentRoad.getQueue().remove(this);
        currentRoad.getCrossedThisSecond().add(this);

        roadIndex++;
        position = 0;
        currentRoad = itinerary.get(roadIndex);
        currentRoad.getVehicles().add(this);

        if (!itinerary.get(roadIndex).isAllowed(this)) {
            commit(itinerary.get(roadIndex), OffenceType.PROHIBITED_ROAD);
        }
    }

    
    public boolean hasPassed(double p) {
        return previousPosition <= p && p <= newPosition;
    }

    
    public void startSecond() {
        actualSpeed = 0;
    }

    
    public void reset() {
        currentRoad = null;
        roadIndex = 0;
        position = 0;
        previousPosition = 0;
        newPosition = 0;
        actualSpeed = 0;
        arrivalTime = -1;
        left = false;
        committedOffences.clear();
    }

   
    public String getRegistration() {
        return registration;
    }

  
    public double getMaxSpeed() {
        return maxSpeed;
    }

    
    public double getUsualSpeed() {
        return usualSpeed;
    }

    
    public boolean isRunsRedLights() {
        return runsRedLights;
    }

   
    public List<Road> getItinerary() {
        return itinerary;
    }

    
    public Road getCurrentRoad() {
        return currentRoad;
    }

    
    public double getPosition() {
        return position;
    }

   
    public double getActualSpeed() {
        return actualSpeed;
    }

   
    public int getArrivalTime() {
        return arrivalTime;
    }

   
    public Map<Road, Set<OffenceType>> getCommittedOffences() {
        return committedOffences;
    }

   
    public boolean isLeft() {
        return left;
    }
}