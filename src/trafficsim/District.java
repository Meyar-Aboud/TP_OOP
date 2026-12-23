package trafficsim;

import java.util.ArrayList;
import java.util.List;

/**
 * A district: the network of roads and intersections, updated second by second.
 *
 * @author [MY NAME]
 */
public class District {

    private List<Road> roads = new ArrayList<>();
    private List<Intersection> intersections = new ArrayList<>();

    /**
     * Adds a road to the district and also to the incoming roads of its end
     * intersection.
     *
     * @param r the road to add
     */
    public void addRoad(Road r) {
        // TODO: also add r to the incoming roads of its end intersection
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Adds an intersection to the district.
     *
     * @param i the intersection to add
     */
    public void addIntersection(Intersection i) {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Closes an urban street to heavy vehicles.
     *
     * @param s the urban street to close
     */
    public void closeToHeavy(UrbanStreet s) {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Displays the network of this district.
     */
    public void displayNetwork() {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Step a: updates the lights of every intersection.
     */
    public void updateLights() {
        // TODO: step a: every intersection
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Clears every road's per-second lists.
     */
    public void startSecond() {
        // TODO: clear every road's per-second lists
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Resets the district to time 0.
     */
    public void reset() {
        // TODO: time 0
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * @return the roads of this district, in order of addition
     */
    public List<Road> getRoads() {
        // TODO: return roads
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * @return the intersections of this district, in order of addition
     */
    public List<Intersection> getIntersections() {
        // TODO: return intersections
        throw new UnsupportedOperationException("TODO");
    }
}
