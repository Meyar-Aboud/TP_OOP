package trafficsim;

/**
 * A traffic light with a color, a counter of elapsed seconds since its last
 * color change, and the color it was created with.
 *
 * @author [MY NAME]
 */
public class TrafficLight {

    private LightColor color;
    private int elapsed;
    private LightColor initialColor;

    /**
     * Creates a traffic light with the given initial color.
     *
     * @param initialColor the color the light starts with
     */
    public TrafficLight(LightColor initialColor) {
        // TODO: color and initialColor = initialColor; elapsed = 0
    }

    /**
     * Advances the light by one second: green lasts 30 seconds then becomes
     * orange; orange lasts 5 seconds then becomes red; red waits.
     */
    public void updateColor() {
        // TODO: one second: green 30 s then orange; orange 5 s then red; red waits
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Turns the light green immediately.
     */
    public void turnGreen() {
        // TODO: turn the light green
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Resets the light to its initial state.
     */
    public void reset() {
        // TODO: back to the initial color, elapsed = 0
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * @return the current color of this light
     */
    public LightColor getColor() {
        // TODO: return color
        throw new UnsupportedOperationException("TODO");
    }
}
