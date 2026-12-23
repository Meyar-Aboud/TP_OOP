package trafficsim;

/**
 * Thrown when a vehicle's speed is not valid (0 &lt; usualSpeed &lt;= maxSpeed).
 *
 * @author [PARTNER NAME]
 */
public class InvalidSpeedException extends TrafficException {

    /**
     * Creates the exception with a message.
     *
     * @param message the detail message
     */
    public InvalidSpeedException(String message) {
        super(message);
        // TODO
    }
}
