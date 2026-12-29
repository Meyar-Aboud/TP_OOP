package trafficsim;

import java.util.HashMap;
import java.util.Map;

/**
 * An intersection controlled by two traffic lights, one per group of incoming
 * roads.
 *
 * @author Aboud
 */
public class TrafficLightIntersection extends Intersection {

    private TrafficLight first;
    private TrafficLight second;
    private Map<Road, TrafficLight> controlledBy = new HashMap<>();

    /**
     * Creates a traffic-light intersection: the first light starts GREEN, the
     * second starts RED.
     */
    public TrafficLightIntersection(String name) {
        super(name);
        first = new TrafficLight(LightColor.GREEN);
        second = new TrafficLight(LightColor.RED);

    }

    /**
     * Assigns a traffic light to an incoming road.
     */
    public void assign(Road r, TrafficLight light) {
        controlledBy.put(r, light);
    }

    /**
     * Gives the traffic light that controls the given incoming road.
     */
    @Override
    public TrafficLight lightFor(Road r) {
        return controlledBy.get(r);
    }

    /**
     * The vehicle at the head of the given road's queue can cross if its light
     * is green, or if it runs red lights (in which case it commits a
     * RED_LIGHT offence when the light is red).
     */
    @Override
    public boolean canCross(Road from) {
        if (controlledBy.get(from).getColor() == LightColor.GREEN || from.getQueue().peek().isRunsRedLights()) {
            return true;
        }
        return false;
    }

    /**
     * Updates the lights: only the non-red light is updated; if it turns red,
     * the other light is turned green.
     */
    @Override
    public void updateLights() {
        first.updateColor();
        second.updateColor();
    }

    /**
     * Displays the state of this intersection's lights.
     */
    public void displayLights() {

    }

    /**
     * Resets this intersection to time 0.
     */
    @Override
    public void reset() {
        first.reset();
        second.reset();
    }

    /**
     * @return the first light
     */
    public TrafficLight getFirst() {
        return first;
    }

    /**
     * @return the second light
     */
    public TrafficLight getSecond() {
        return second;
    }
}
