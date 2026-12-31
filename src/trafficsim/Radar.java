package trafficsim;

/**
 * A speed radar at a fixed position on a road, with a tolerance.
 *
 * @author Benagoune Kinane El Anis
 */
public class Radar implements EnforcementUnit {

    private Road road;
    private double position;
    private double tolerance;

    public Radar(Road road, double position, double tolerance) {
        this.road = road;
        this.position = position;
        this.tolerance = tolerance;
    }

    @Override
    public void detect(int time, OffenceRegister r) {
        for (Vehicle vehicle : road.getMovedThisSecond()) {
            if (vehicle.hasPassed(position)
                    && vehicle.getActualSpeed() > vehicle.legalSpeed(road) + tolerance) {
                r.add(new Offence(vehicle, road, time, OffenceType.SPEEDING,
                        this, vehicle.getActualSpeed()));
            }
        }
    }

    @Override
    public String description() {
        return "Radar " + road.getCode() + " at " + Math.round(position) + " m";
    }
}