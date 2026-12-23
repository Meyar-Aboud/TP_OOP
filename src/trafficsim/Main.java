package trafficsim;

/**
 * Traffic control simulator scenario (university OOP practical).
 *
 * @author [MY NAME], [PARTNER NAME]
 */
public class Main {

    /**
     * Scenario (to build in main, then run the simulation and print the results):
     *
     * - Intersections in order:
     *   E1 (plain), E2 (priority, no main road); L (lights: first controls R1,
     *   second R2); P (priority, main R3); O (officer Saidi, badge 1001);
     *   X (priority, main R6).
     * - Roads in order (from-to, type, m, km/h):
     *   R1 E1-L urban 300 50; R2 E2-L urban 300 50; R3 L-P motorway 600 90 min 60;
     *   R4 L-P urban 210 50 closed to heavy; R5 P-O urban 300 50;
     *   R7 E2-O urban 150 50; R6 O-X urban 200 50.
     * - Vehicles in order (max, usual, runs red, itinerary):
     *   V1 private 150 72 no R1,R3,R5,R6; V2 heavy 90 54 yes R2,R4,R5,R6;
     *   V3 emergency 160 90 no R1,R3,R5,R6; V4 private 120 36 no R7,R6;
     *   V5 private 45 45 no R1,R3,R5,R6.
     * - Placement A: radar R1 at 155 m, tolerance 5; officer Benali, badge 2001,
     *   on R4 at 100 m; camera at the end of R2.
     * - Print: === REGISTER ===, === OFFENCES PER TYPE ===,
     *   === COMMITTED OFFENCES NOT REPORTED ===, === DETECTION RATE ===
     *   (expected 4/10 = 0.40).
     */
    public static void main(String[] args) {
        // TODO: build the scenario
        // 1. Intersections in order: E1; E2 (PriorityIntersection, no main road);
        //    L (TrafficLightIntersection: first light controls R1, second R2);
        //    P (PriorityIntersection, main road R3); O (OfficerIntersection,
        //    officer Saidi, badge 1001); X (PriorityIntersection, main road R6).
        // 2. Roads in order: R1 (E1->L, UrbanStreet, 300 m, 50); R2 (E2->L,
        //    UrbanStreet, 300 m, 50); R3 (L->P, MotorwaySection, 600 m, 90, min 60);
        //    R4 (L->P, UrbanStreet, 210 m, 50, closed to heavy); R5 (P->O,
        //    UrbanStreet, 300 m, 50); R7 (E2->O, UrbanStreet, 150 m, 50);
        //    R6 (O->X, UrbanStreet, 200 m, 50).
        // 3. Vehicles in order: V1 (PrivateVehicle, 150, 72, no, R1,R3,R5,R6);
        //    V2 (HeavyVehicle, 90, 54, yes, R2,R4,R5,R6);
        //    V3 (EmergencyVehicle, 160, 90, no, R1,R3,R5,R6);
        //    V4 (PrivateVehicle, 120, 36, no, R7,R6);
        //    V5 (PrivateVehicle, 45, 45, no, R1,R3,R5,R6).
        // 4. Placement A: radar on R1 at 155 m (tolerance 5); officer Benali
        //    (badge 2001) on R4 at 100 m; camera at the end of R2.
        // 5. Create the Simulation and run() it.
        // 6. Print: === REGISTER ===, === OFFENCES PER TYPE ===,
        //    === COMMITTED OFFENCES NOT REPORTED ===, === DETECTION RATE ===.
    }
}
