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
   public TrafficLightIntersection(String code, String name) {
    super(code, name);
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
    Vehicle v = from.getQueue().peek();

    if (v != null) {
        if (controlledBy.get(from).getColor() == LightColor.GREEN) {
            return true;
        }

        if (v.isRunsRedLights()) {
            if (controlledBy.get(from).getColor() == LightColor.RED) {
                v.commit(from, OffenceType.RED_LIGHT);
            }
            return true;
        }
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

    System.out.println("========== TRAFFIC LIGHTS ==========");
    System.out.println("Intersection: " + getCode() + " - " + getName());

    System.out.println("\nFirst light: " + first.getColor());
    System.out.println("Controlled roads:");

    for (Map.Entry<Road, TrafficLight> entry : controlledBy.entrySet()) {
        if (entry.getValue() == first) {
            Road r = entry.getKey();
            System.out.println("  " + r.getCode() + " - " + r.getName());
        }
    }

    System.out.println("\nSecond light: " + second.getColor());
    System.out.println("Controlled roads:");

    for (Map.Entry<Road, TrafficLight> entry : controlledBy.entrySet()) {
        if (entry.getValue() == second) {
            Road r = entry.getKey();
            System.out.println("  " + r.getCode() + " - " + r.getName());
        }
    }

    System.out.println("====================================");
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
