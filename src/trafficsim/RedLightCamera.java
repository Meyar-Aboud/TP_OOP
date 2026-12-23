package trafficsim;

/**
 * A red-light camera at the end of a road: reports every vehicle that crosses
 * the intersection while the controlling light is red, including emergency
 * vehicles.
 *
 * @author [PARTNER NAME]
 */
public class RedLightCamera implements EnforcementUnit {

    private Road road;
    private TrafficLight light;

    /**
     * Creates a camera at the end of the given road, on the light of the end
     * intersection that controls it.
     *
     * @param road the road the camera watches
     */
    public RedLightCamera(Road road) {
        // TODO: road = road; light = road's end intersection lightFor(road)
    }

    /**
     * Reports every vehicle of this road's crossedThisSecond list while the
     * light is red (emergencies too).
     *
     * @param time the current simulation time (in seconds)
     * @param r    the offence register to report into
     */
    @Override
    public void detect(int time, OffenceRegister r) {
        // TODO: every vehicle in road.crossedThisSecond while light is RED, emergencies too
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * @return a description, e.g. "Camera at the end of R2"
     */
    @Override
    public String description() {
        // TODO: e.g. Camera at the end of R2
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * @return the road the camera watches
     */
    public Road getRoad() {
        // TODO: return road
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * @return the light controlling the camera's road
     */
    public TrafficLight getLight() {
        // TODO: return light
        throw new UnsupportedOperationException("TODO");
    }
}
