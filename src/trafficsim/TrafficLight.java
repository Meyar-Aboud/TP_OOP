package trafficsim;

/**
 * @author Aboud
 */
public class TrafficLight {

    private LightColor color;
    private int elapsed;
    private LightColor initialColor;

    public TrafficLight(LightColor initialColor) {
        this.initialColor = initialColor;
        this.elapsed = 0;
        this.color = initialColor;
    }

    public void updateColor() {
        this.elapsed++;
        if (initialColor == LightColor.GREEN) {
            if (elapsed == 30) {
                turnOrange();
            } else if (elapsed == 35) {
                turnRed();
            } else if (elapsed == 70) {
                this.elapsed = 0;
                this.turnGreen();
            }
        } else {
            if (elapsed == 35) {
                turnGreen();
            } else if (elapsed == 65) {
                turnOrange();
            } else if (elapsed == 70) {
                this.elapsed = 0;
                this.turnRed();
            }
        }

    }

    public void turnGreen() {
        this.color = LightColor.GREEN;
    }

    public void turnOrange() {
        this.color = LightColor.ORANGE;
    }

    public void turnRed() {
        this.color = LightColor.RED;
    }

    public void reset() {
        elapsed = 0;
        this.color = initialColor;
    }

    public LightColor getColor() {
        return color;
    }
}
