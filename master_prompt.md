# Task: initialize the Java project for a traffic control simulator

University OOP practical. My partner and I write ALL the logic ourselves. You only create the project and the declarations. Class and method names come from our professors' reference design: keep them exactly. Do not add types, methods or attributes beyond what is listed here.

## 1. Rules for bodies
- Every concrete method: `// TODO: <rule given below>` then `throw new UnsupportedOperationException("TODO");`
- This also applies to trivial methods (getters, "does nothing", "returns false").
- Abstract and interface methods: no body.
- Constructors: only a `// TODO` comment. No field assignments.
- Allowed exceptions to the above: `super(...)` calls where Java requires them, and initializing collection fields to empty.
- No `final` fields.

## 2. Project
- Use the installed JDK (17 or newer). Show me `javac -version`. If there is none, ask before installing.
- Console only. No Maven, Gradle or external libraries.
- `src/trafficsim/*.java`, single package `trafficsim`, one top-level type per file.
- `README.md` with: compile `javac -d out src/trafficsim/*.java`, run `java -cp out trafficsim.Main`.
- `.gitignore` containing `out/`, then `git init`. Do not push.

## 3. Conventions
- All attributes `private` (collections: `List`/`ArrayList` unless stated).
- Javadoc on each type with `@author`: `[A]` = [MY NAME], `[B]` = [PARTNER NAME], `[AB]` = both. A method tagged `[A]` inside a `[B]` class gets its own `@author`.
- "get: a, b" means declare a getter for each of those attributes.

## 4. Network and traffic

**District** [A]
- `List<Road> roads`, `List<Intersection> intersections` (order of addition)
- `void addRoad(Road r)` // also add r to the incoming roads of its end intersection
- `void addIntersection(Intersection i)`
- `void closeToHeavy(UrbanStreet s)`
- `void displayNetwork()`
- `void updateLights()` // step a: every intersection
- `void startSecond()` // clear every road's per-second lists
- `void reset()` // time 0
- get: roads, intersections

**abstract Road** [A]
- `String code`, `String name`, `double length`, `double speedLimit`, `Intersection start`, `Intersection end`
- `List<Vehicle> vehicles` (still driving, in order of entry)
- `LinkedList<Vehicle> queue` (waiting at the end, FIFO)
- `List<Vehicle> movedThisSecond`, `List<Vehicle> crossedThisSecond` (read by enforcement units)
- ctor `(String code, String name, Intersection start, Intersection end, double length, double speedLimit)`
- `abstract boolean isAllowed(Vehicle v)`
- `void enterQueue(Vehicle v)` // FIFO; an emergency goes ahead of ordinary vehicles, behind waiting emergencies
- `void displayVehicles()` // driving and waiting, with position and speed
- `void startSecond()`
- `void reset()`
- get: code, name, length, speedLimit, start, end, vehicles, queue, movedThisSecond, crossedThisSecond

**UrbanStreet extends Road** [A]
- `boolean closedToHeavy`
- ctor: as Road
- `void closeToHeavy()`
- `boolean isAllowed(Vehicle v)` // false if closed and v.isHeavy()

**MotorwaySection extends Road** [A]
- `double minSpeed`
- ctor: as Road, plus `double minSpeed`
- `boolean isAllowed(Vehicle v)` // false if max speed or legal speed here < minSpeed

**abstract Intersection** [A]
- `String code`, `String name`, `List<Road> incomingRoads` (order of addition = order examined)
- ctor `(String code, String name)`
- `void addIncomingRoad(Road r)`
- `abstract boolean canCross(Road from)` // about the vehicle at the head of from's queue
- `void crossVehicles(int time)` // step d: for each incoming road, the head crosses if it is an emergency or canCross(road); at most one per road
- `void updateLights()` // nothing here
- `TrafficLight lightFor(Road r)` // null here
- `void reset()`
- get: code, name, incomingRoads

**PriorityIntersection extends Intersection** [A]
- `Road mainRoad`
- ctor `(String code, String name)`
- `void setMainRoad(Road r)`
- `boolean canCross(Road from)` // main road, or nobody waiting on the main road

**TrafficLightIntersection extends Intersection** [A]
- `TrafficLight first`, `TrafficLight second`, `Map<Road, TrafficLight> controlledBy`
- ctor `(String code, String name)` // first starts GREEN, second RED
- `void assign(Road r, TrafficLight light)`
- `TrafficLight lightFor(Road r)`
- `boolean canCross(Road from)` // green, or the head runs red lights (commit RED_LIGHT if the light is red)
- `void updateLights()` // update only the non-red light; if it turns red, turnGreen() the other
- `void displayLights()`
- `void reset()`
- get: first, second

**OfficerIntersection extends Intersection** [A]
- `TrafficOfficer officer`, `Vehicle authorized` (this second's choice)
- ctor `(String code, String name, TrafficOfficer officer)`
- `void crossVehicles(int time)` // authorized = officer.authorize(incoming roads), then super
- `boolean canCross(Road from)` // head of from is the authorized vehicle

**TrafficLight** [A]
- `LightColor color`, `int elapsed`, `LightColor initialColor`
- ctor `(LightColor initialColor)`
- `void updateColor()` // one second: green 30 s then orange; orange 5 s then red; red waits
- `void turnGreen()`
- `void reset()`
- get: color

**enum LightColor** [A]: `GREEN, ORANGE, RED`

**TrafficOfficer extends PoliceOfficer** [A]
- ctor `(String badge, String name)`
- `Vehicle authorize(List<Road> incoming)` // among queue heads: earliest arrival; tie: road examined first

## 5. Vehicles, enforcement, offences

**abstract Vehicle** [B]
- `String registration`, `double maxSpeed`, `double usualSpeed`, `boolean runsRedLights`
- `List<Road> itinerary`, `Road currentRoad`, `int roadIndex` (index of currentRoad in itinerary), `double position`
- `Map<Road, Set<OffenceType>> committedOffences` (LinkedHashMap; each road and type once)
- `double previousPosition`, `double newPosition` (this second's move; cross() must not change them)
- `double actualSpeed`, `int arrivalTime`, `boolean left`
- ctor `(String registration, double maxSpeed, double usualSpeed, boolean runsRedLights, List<Road> itinerary)`
- `abstract double legalSpeed(Road r)`
- `boolean isHeavy()`, `boolean isEmergency()` // false here
- `void commit(Road r, OffenceType t)`
- `void depart()` [A] // position 0 of first road; commit PROHIBITED_ROAD if not allowed
- `void move(int time)` [A] // step c: usualSpeed*1000/3600 m, stop at the end; add to movedThisSecond; commit SPEEDING on actual speed; at the end leave the district, or record arrival time and enter the queue
- `void cross()` [A] // step d: leave queue, add to crossedThisSecond, position 0 of next road; commit PROHIBITED_ROAD if not allowed
- `boolean hasPassed(double p)` // previousPosition <= p <= newPosition
- `void startSecond()` // actualSpeed = 0
- `void reset()`
- get: registration, maxSpeed, usualSpeed, runsRedLights, itinerary, currentRoad, position, actualSpeed, arrivalTime, committedOffences, left

**PrivateVehicle, HeavyVehicle, EmergencyVehicle extend Vehicle** [B]
- ctor: as Vehicle
- each overrides `legalSpeed(Road r)` // limit x 1 / x 0.8 / x 1.3
- HeavyVehicle overrides `isHeavy()` // true
- EmergencyVehicle overrides `isEmergency()` // true, and `commit(...)` // does nothing

**interface EnforcementUnit** [B]
- `void detect(int time, OffenceRegister r)`
- `String description()` // author shown with an offence

**abstract PoliceOfficer** [B]
- `String badge`, `String name`
- ctor `(String badge, String name)`
- get: badge, name

**EnforcementOfficer extends PoliceOfficer implements EnforcementUnit** [B]
- `Road road`, `double position`
- ctor `(String badge, String name, Road road, double position)`
- `detect` // vehicles in road.movedThisSecond that passed; speeding (no tolerance) and prohibited road; never emergencies
- `description` // e.g. Officer Benali (R4 at 100 m)

**Radar implements EnforcementUnit** [B]
- `Road road`, `double position`, `double tolerance`
- ctor `(Road road, double position, double tolerance)`
- `detect` // passed, and actualSpeed > legalSpeed + tolerance (emergencies too)
- `description` // e.g. Radar R1 at 155 m

**RedLightCamera implements EnforcementUnit** [B]
- `Road road`, `TrafficLight light`
- ctor `(Road road)` // light = road's end intersection lightFor(road)
- `detect` // every vehicle in road.crossedThisSecond while light is RED, emergencies too
- `description` // e.g. Camera at the end of R2
- get: road, light

**Offence** [B] (a REPORTED offence)
- `Vehicle vehicle`, `Road road`, `int time`, `OffenceType type`, `EnforcementUnit author`, `double measuredSpeed`
- ctor `(Vehicle vehicle, Road road, int time, OffenceType type, EnforcementUnit author)`
- second ctor, same plus `double measuredSpeed` (speeding)
- `String toString()` // 8 | V1 | R1 | SPEEDING | Radar R1 at 155 m | 72.0 km/h
- get: vehicle, road, time, type, author, measuredSpeed

**enum OffenceType** [B]: `SPEEDING, RED_LIGHT, PROHIBITED_ROAD`

**OffenceRegister** [B]
- `List<Offence> offences` (order reported)
- `void add(Offence o)`
- `List<Offence> byVehicle(Vehicle v)`
- `List<Offence> byType(OffenceType t)`
- `int countBy(EnforcementUnit u)`
- `int size()`
- `boolean contains(Vehicle v, Road r, OffenceType t)`
- `void removeEmergency()`
- get: offences

**Scenario** [B]
- `List<Vehicle> vehicles` (departure order)
- `void addVehicle(Vehicle v) throws InvalidItineraryException, InvalidSpeedException` // itinerary must be continuous; 0 < usualSpeed <= maxSpeed
- get: vehicles

**Placement** [B]
- `List<EnforcementUnit> units`
- `void addOfficer(EnforcementOfficer o)`
- `void addRadar(Radar radar)`
- `void addCamera(RedLightCamera c) throws InvalidPlacementException` // c has no light
- get: units

**Simulation** [B]
- `District district`, `Scenario scenario`, `Placement placement`, `OffenceRegister register`, `int time`, `int nextDeparture`
- ctor `(District district, Scenario scenario, Placement placement)`
- `void run()` // time 0: reset everything, empty register; step() until all vehicles left; removeEmergency()
- `void step()` // time++, per-second resets, a lights, b one departure, c moves (iterate over a copy), d crossings, e detect
- `int countCommitted()`
- `double detectionRate()` // reported committed / committed; no division by zero
- `List<String> unreported()` // lines like V1 | R5 | SPEEDING
- get: register

## 6. Exceptions [B]
- `TrafficException extends Exception`
- `InvalidItineraryException`, `InvalidSpeedException`, `InvalidPlacementException`, each `extends TrafficException`
- Each has ctor `(String message)` calling `super(message)`.

## 7. Main [AB]
`main` contains only comments, no exception. Copy this scenario into them:
- Intersections in order: E1, E2 (priority, no main road); L (lights: first controls R1, second R2); P (priority, main R3); O (officer Saidi, badge 1001); X (priority, main R6).
- Roads in order (from-to, type, m, km/h): R1 E1-L urban 300 50; R2 E2-L urban 300 50; R3 L-P motorway 600 90 min 60; R4 L-P urban 210 50 closed to heavy; R5 P-O urban 300 50; R7 E2-O urban 150 50; R6 O-X urban 200 50.
- Vehicles in order (max, usual, runs red, itinerary): V1 private 150 72 no R1,R3,R5,R6; V2 heavy 90 54 yes R2,R4,R5,R6; V3 emergency 160 90 no R1,R3,R5,R6; V4 private 120 36 no R7,R6; V5 private 45 45 no R1,R3,R5,R6.
- Placement A: radar R1 at 155 m, tolerance 5; officer Benali, badge 2001, on R4 at 100 m; camera at the end of R2.
- Print: `=== REGISTER ===`, `=== OFFENCES PER TYPE ===`, `=== COMMITTED OFFENCES NOT REPORTED ===`, `=== DETECTION RATE ===` (expected 4/10 = 0.40).

## 8. Finish
Compile and run with zero errors. There must be 31 files (30 types + Main). Tell me about any signature you had to change; change none silently.
