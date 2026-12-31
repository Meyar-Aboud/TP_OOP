package trafficsim;

import java.util.ArrayList;
import java.util.List;

/**

 * @author Benagoune Kinane El Anis
 */
public class Simulation {

    private District district;
    private Scenario scenario;
    private Placement placement;
    private OffenceRegister register;
    private int time;
    private int nextDeparture;

    public Simulation(District district, Scenario scenario, Placement placement) {
        this.district = district;
        this.scenario = scenario;
        this.placement = placement;
        register = new OffenceRegister();
    }

    public void run() {
        time = 0;
        nextDeparture = 0;
        district.reset();
        for (Vehicle v : scenario.getVehicles()) {
            v.reset();
        }
        register = new OffenceRegister();

        while (!allVehiclesLeft()) {
            step();
        }
        register.removeEmergency();
    }

    public void step() {
        time++;
        for (Vehicle v : scenario.getVehicles()) {
            v.startSecond();
        }
        district.startSecond();

      
        district.updateLights();

       
        if (nextDeparture < scenario.getVehicles().size()) {
            scenario.getVehicles().get(nextDeparture).depart();
            nextDeparture++;
        }

       
        for (Road road : district.getRoads()) {
            for (Vehicle v : new ArrayList<>(road.getVehicles())) {
                v.move(time);
            }
        }

       
       for (Intersection i : district.getIntersections()) {
    i.crossVehicles(time);
}

       
        for (EnforcementUnit unit : placement.getUnits()) {
            unit.detect(time, register);
        }
    }

    private boolean allVehiclesLeft() {
        if (nextDeparture < scenario.getVehicles().size()) {
            return false;
        }
        for (Vehicle v : scenario.getVehicles()) {
            if (!v.isLeft()) {
                return false;
            }
        }
        return true;
    }

    public int countCommitted() {
        int count = 0;
        for (Vehicle v : scenario.getVehicles()) {
            for (Road road : v.getCommittedOffences().keySet()) {
                count += v.getCommittedOffences().get(road).size();
            }
        }
        return count;
    }

    public List<String> unreported() {
        List<String> lines = new ArrayList<>();
        for (Vehicle v : scenario.getVehicles()) {
            for (Road road : v.getCommittedOffences().keySet()) {
                for (OffenceType type : v.getCommittedOffences().get(road)) {
                    if (!register.contains(v, road, type)) {
                        lines.add(v.getRegistration() + " | " + road.getCode() + " | " + type);
                    }
                }
            }
        }
        return lines;
    }

    public double detectionRate() {
        int committed = countCommitted();
        if (committed == 0) {
            return 0;
        }
        int reported = committed - unreported().size();
        return (double) reported / committed;
    }

    public OffenceRegister getRegister() {
        return register;
    }
}