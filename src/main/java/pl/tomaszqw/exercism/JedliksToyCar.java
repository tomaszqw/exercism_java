package pl.tomaszqw.exercism;

public class JedliksToyCar {
    private static final int METERS_PER_DRIVE = 20;
    private static final int BATTERY_USAGE = 1;

    private int distance;
    private int batteryPercentage;

    public JedliksToyCar() {
        this.distance = 0;
        this.batteryPercentage = 100;
    }

    public static JedliksToyCar buy() {
        return new JedliksToyCar();
    }

    public String distanceDisplay() {
        return "Driven " + distance + " meters";
    }

    public String batteryDisplay() {
        return batteryPercentage > 0 ? "Battery at " + batteryPercentage + "%" : "Battery empty";
    }

    public void drive() {
        if (batteryPercentage != 0) {
            distance += METERS_PER_DRIVE;
            batteryPercentage -= BATTERY_USAGE;
        }
    }

}
