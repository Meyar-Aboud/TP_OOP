package trafficsim;

/**
 * A priority intersection: vehicles on the main road cross first, or vehicles
 * on another road cross when nobody is waiting on the main road.
 *
 * @author Aboud
 */
public class PriorityIntersection extends Intersection {

    private Road mainRoad;

    /**
     * Creates a priority intersection.
     */
   public PriorityIntersection(String code, String name) {
    super(code, name);
}

    /**
     * Sets the main road of this intersection.
     */
    public void setMainRoad(Road r) {
        this.mainRoad = r;
    }

    /**
     * The vehicle at the head of the given road's queue can cross if it is on
     * the main road, or if nobody is waiting on the main road.
     */
    @Override
    public boolean canCross(Road from) {
        if (from == mainRoad || this.mainRoad.getQueue().isEmpty()) {
            return true;
        }
        return false;
    }
}
