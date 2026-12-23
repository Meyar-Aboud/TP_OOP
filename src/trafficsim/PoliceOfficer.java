package trafficsim;

/**
 * A police officer identified by a badge number and a name.
 *
 * @author [PARTNER NAME]
 */
public abstract class PoliceOfficer {

    private String badge;
    private String name;

    /**
     * Creates a police officer.
     *
     * @param badge the badge number
     * @param name  the name
     */
    protected PoliceOfficer(String badge, String name) {
        // TODO: store badge and name
    }

    /**
     * @return the badge number
     */
    public String getBadge() {
        // TODO: return badge
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * @return the name
     */
    public String getName() {
        // TODO: return name
        throw new UnsupportedOperationException("TODO");
    }
}
