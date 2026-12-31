package trafficsim;

/**

 *
 * @author Benagoune Kinane El Anis
 */
public class RedLightCamera implements EnforcementUnit {

    private Road road;
    private TrafficLight light;

    public RedLightCamera(Road road) {
        this.road = road;
        this.light = road.getEnd().lightFor(road);
    }

    @Override
    public void detect(int time, OffenceRegister r) {
        if (light.getColor() == LightColor.RED) {
            for (Vehicle v : road.getCrossedThisSecond()) {
                r.add(new Offence(v, road, time, OffenceType.RED_LIGHT, this));
            }
        }
    }

    @Override
    public String description() {
        return "Camera at the end of " + road.getCode();
    }

    public Road getRoad() {
        return road;
    }

    public TrafficLight getLight() {
        return light;
    }
}