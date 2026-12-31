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

    public void displayNetwork() {

    System.out.println("========== DISTRICT NETWORK ==========");

    System.out.println("\n--- INTERSECTIONS ---");

    ListIterator<Intersection> iit = intersections.listIterator();

    while (iit.hasNext()) {
        Intersection i = iit.next();

        System.out.println(i.getCode() + " : " + i.getName());
    }

    System.out.println("\n--- ROADS ---");

    ListIterator<Road> rit = roads.listIterator();

    while (rit.hasNext()) {
        Road r = rit.next();

        System.out.println(
                r.getCode() + " : " + r.getName()
                + " | Start: " + r.getStart().getCode()
                + " | End: " + r.getEnd().getCode()
                + " | Length: " + r.getLength() + " m"
                + " | Speed limit: " + r.getSpeedLimit() + " km/h"
        );
    }

    System.out.println("=======================================");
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
            i.reset();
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
