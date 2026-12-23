package trafficsim;

/**
 * Thrown when an enforcement unit is placed on a road that has no controlling
 * light.
 *
 * @author [PARTNER NAME]
 */
public class InvalidPlacementException extends TrafficException {

    /**
     * Creates the exception with a message.
     *
     * @param message the detail message
     */
    public InvalidPlacementException(String message) {
        super(message);
        // TODO
    }
}
