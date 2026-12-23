package trafficsim;

/**
 * A priority intersection: vehicles on the main road cross first, or vehicles
 * on another road cross when nobody is waiting on the main road.
 *
 * @author [MY NAME]
 */
public class PriorityIntersection extends Intersection {

    private Road mainRoad;

    /**
     * Creates a priority intersection.
     *
     * @param code the intersection code
     * @param name the intersection name
     */
    public PriorityIntersection(String code, String name) {
        super(code, name);
        // TODO
    }

    /**
     * Sets the main road of this intersection.
     *
     * @param r the main road
     */
    public void setMainRoad(Road r) {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * The vehicle at the head of the given road's queue can cross if it is on
     * the main road, or if nobody is waiting on the main road.
     *
     * @param from the road the vehicle arrives from
     * @return main road, or nobody waiting on the main road
     */
    @Override
    public boolean canCross(Road from) {
        // TODO: main road, or nobody waiting on the main road
        throw new UnsupportedOperationException("TODO");
    }
}
