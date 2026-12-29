package trafficsim;

import java.util.ArrayList;
import java.util.List;

/**
 * @author Benagoune Kinane El Anis
 */

public class OffenceRegister {
    private List<Offence> offences = new ArrayList<>();


public void add( Offence o){
    offences.add(o);
}
public int size( ){
    return offences.size();
}
public List<Offence> getOffences() {
    return offences;
}

public List<Offence> byVehicle(Vehicle v) {
    List<Offence> result = new ArrayList<>();
    for (Offence o : offences) {
        if (o.getVehicle() == v) {
            result.add(o);
        }
    }
    return result;
}
public List<Offence> byType(OffenceType t) {
    List<Offence> result = new ArrayList<>();
    for (Offence o : offences) {
        if (o.getType() == t) {
            result.add(o);
        }
    }
    return result;
}
public int countBy( EnforcementUnit u){
    int count = 0;
    for(Offence o : offences){
        if(o.getAuthor()==u){
            count++;
        }
    }
    return count;
}
public boolean contains(Vehicle v, Road r, OffenceType t) {
    for (Offence o : offences) {
        if (o.getVehicle() == v && o.getRoad() == r && o.getType() == t) {
            return true;
        }
    }
    return false;
}
public void removeEmergency() {
    for (int i = offences.size() - 1; i >= 0; i--) {
        if (offences.get(i).getVehicle().isEmergency()) {
            offences.remove(i);
        }
    }
}
}