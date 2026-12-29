import trafficsim;

public class Radar {
    private Road road;
      private double position;
    private double tolerance;

    public Radar(Road road, double position, double tolerance){
        this.road = road;
        this.position = position;
        this.tolerance = tolerance;
    }
    @Override
     public void detect(int time, OffenceRegister r) {
        for (Vehicle vehicle : road.getVehicles()) {
            if (vehicle.passed(position, time)
                    && vehicle.actualSpeed() > road.legalSpeed() + tolerance) {
                r.report(vehicle, this, time);
            }
        }
    }
     public String description() {
        return "Radar " + road.getId() + " at " + position + " m";
    }


}