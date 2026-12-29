package trafficsim;
import java.util.Locale;
/**
 * @author Benagoune Kinane El Anis
 */
public class Offence {

    private Vehicle vehicle;
    private Road road;
    private int time;
    private OffenceType type;
    private EnforcementUnit author;
    private double measuredSpeed;

     public Offence(Vehicle vehicle, Road road, int time, OffenceType type, EnforcementUnit author ){
        this.vehicle=vehicle;
        this.road=road;
        this.time=time;
        this.type=type;
        this.author=author;
     }
     public Offence(Vehicle vehicle, Road road, int time, OffenceType type,
               EnforcementUnit author, double measuredSpeed) {
    this(vehicle, road, time, type, author);
    this.measuredSpeed = measuredSpeed;


     }
     @Override 
     public String toString(){
         String ligne = time + " | " + vehicle.getRegistration() + " | "
            + road.getCode() + " | " + type + " | " + author.description();

    if (type == OffenceType.SPEEDING) {
        ligne += " | " + String.format(Locale.US, "%.1f", measuredSpeed) + " km/h";
    }
    return ligne;
}
public Vehicle getVehicle() {
    return vehicle;
}

public Road getRoad() {
    return road;
}

public int getTime() {
    return time;
}

public OffenceType getType() {
    return type;
}

public EnforcementUnit getAuthor() {
    return author;
}

public double getMeasuredSpeed() {
    return measuredSpeed;
}
}