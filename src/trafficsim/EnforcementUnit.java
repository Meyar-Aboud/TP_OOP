
package trafficsim;
//@ author Benagoune Kinane El Anis
public interface EnforcementUnit {

    void detect(int time, OffenceRegister register);

    String description();
}