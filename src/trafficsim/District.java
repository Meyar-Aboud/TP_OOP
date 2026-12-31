package trafficsim;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/**
 * A district: the network of roads and intersections, updated second by second.
 *
 * @author Aboud
 */
public class District {

    private List<Road> roads = new ArrayList<>();
    private List<Intersection> intersections = new ArrayList<>();

    /**
     * Adds a road to the district and also to the incoming roads of its end
     * intersection.
     */
    public void addRoad(Road r) {
        this.roads.add(r);
        r.getEnd().addIncomingRoad(r);
    }

    /**
     * Adds an intersection to the district.
     */
    public void addIntersection(Intersection i) {
        this.intersections.add(i);
    }

    /**
     * Closes an urban street to heavy vehicles.
     */
    public void closeToHeavy(UrbanStreet s) {
        s.closeToHeavy();
    }

    /**
     * Displays the network of this district.
     */
    public void displayNetwork() {

    }

    /**
     * Step a: updates the lights of every intersection.
     */
    public void updateLights() {
        ListIterator<Intersection> it = intersections.listIterator();
        while (it.hasNext()) {
            Intersection i = it.next();
            i.updateLights();
        }
    }

    /**
     * Clears every road's per-second lists.
     */
    public void startSecond() {
        ListIterator<Road> it = roads.listIterator();
        while (it.hasNext()) {
            Road r = it.next();
            r.startSecond();
        }
    }

    /**
     * Resets the district to time 0.
     */
    public void reset() {
        ListIterator<Road> it = roads.listIterator();
        while (it.hasNext()) {
            Road r = it.next();
            r.reset();
        }
        ListIterator<Intersection> iit = intersections.listIterator();
        while (iit.hasNext()) {
            Intersection i = iit.next();
            i.updateLights();
        }

    }

    /**
     * @return the roads of this district, in order of addition
     */
    public List<Road> getRoads() {
        return roads;
    }

    /**
     * @return the intersections of this district, in order of addition
     */
    public List<Intersection> getIntersections() {
        return intersections;
    }
}
