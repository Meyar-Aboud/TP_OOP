package trafficsim;

/**
 
 *
 * @author Benagoune Kinane El Anis
 */

public abstract class PoliceOfficer {

    private String badge;
    private String name;

    protected PoliceOfficer(String badge, String name) {
        this.badge = badge;
        this.name = name;
    }
     public String getBadge() {
        return badge;
    }
     public String getName() {
        return name;
    }
}