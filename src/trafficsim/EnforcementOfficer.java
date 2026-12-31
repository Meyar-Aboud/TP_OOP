package trafficsim;
/**
 * @author Benagoune Kinane El Anis
 */
public class EnforcementOfficer extends PoliceOfficer implements EnforcementUnit{
    private Road road;
    private double position; 

    public EnforcementOfficer (String badge, String name, Road road, double position){
         super(badge, name);
         this.road = road;
         this.position = position;
    }
  @Override
public void detect(int time, OffenceRegister r) {
    for (Vehicle v : road.getMovedThisSecond()) {
        if (v.hasPassed(position) && !v.isEmergency()) {
            if (v.getActualSpeed() > v.legalSpeed(road)) {
                r.add(new Offence(v, road, time, OffenceType.SPEEDING, this, v.getActualSpeed()));
            }
            if (!road.isAllowed(v)) {
                r.add(new Offence(v, road, time, OffenceType.PROHIBITED_ROAD, this));
            }
        }
    }
}

public String description() {
    return "Officer " + getName() + " (" + road.getCode() + " at " + Math.round(position) + " m)";
}
}