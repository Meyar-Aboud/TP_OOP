package trafficsim;

public class RedLightCamera implements EnforcementUnit {

    private Road road;

    public RedLightCamera(Road road) {
        this.road = road;
    }

    @Override
    public void detect(int time, OffenceRegister r) {
        for (Vehicle vehicle : road.getVehicles()) {
             boolean crossedEnd = vehicle.passed(road.getLength(), time);
             boolean redLight = road.getEndIntersection().isRedFor(road);
              if (crossedEnd && redLight) {
                r.report(vehicle, this, time, OffenceType.RED_LIGHT);
            }
        }
    }
    public String description() {
        return "Camera at the end of " + road.getId();
    }
}