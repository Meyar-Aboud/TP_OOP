
package trafficsim;

public interface EnforcementUnit {

    void detect(int time, OffenceRegister register);

    String description();
}
