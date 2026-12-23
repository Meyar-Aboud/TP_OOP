package trafficsim;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * An intersection controlled by two traffic lights, one per group of incoming
 * roads.
 *
 * @author [MY NAME]
 */
public class TrafficLightIntersection extends Intersection {

    private TrafficLight first;
    private TrafficLight second;
    private Map<Road, TrafficLight> controlledBy = new LinkedHashMap<>();

    /**
     * Creates a traffic-light intersection: the first light starts GREEN, the
     * second starts RED.
     *
     * @param code the intersection code
     * @param name the intersection name
     */
    public TrafficLightIntersection(String code, String name) {
        super(code, name);
        // TODO: first starts GREEN, second RED
    }

    /**
     * Assigns a traffic light to an incoming road.
     *
     * @param r     the incoming road
     * @param light the light controlling it
     */
    public void assign(Road r, TrafficLight light) {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Gives the traffic light that controls the given incoming road.
     *
     * @param r the incoming road
     * @return the light controlling r
     */
    @Override
    public TrafficLight lightFor(Road r) {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * The vehicle at the head of the given road's queue can cross if its light
     * is green, or if it runs red lights (in which case it commits a
     * RED_LIGHT offence when the light is red).
     *
     * @param from the road the vehicle arrives from
     * @return green, or the head runs red lights (commit RED_LIGHT if the light is red)
     */
    @Override
    public boolean canCross(Road from) {
        // TODO: green, or the head runs red lights (commit RED_LIGHT if the light is red)
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Updates the lights: only the non-red light is updated; if it turns red,
     * the other light is turned green.
     */
    @Override
    public void updateLights() {
        // TODO: update only the non-red light; if it turns red, turnGreen() the other
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Displays the state of this intersection's lights.
     */
    public void displayLights() {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Resets this intersection to time 0.
     */
    @Override
    public void reset() {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * @return the first light
     */
    public TrafficLight getFirst() {
        // TODO: return first
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * @return the second light
     */
    public TrafficLight getSecond() {
        // TODO: return second
        throw new UnsupportedOperationException("TODO");
    }
}
