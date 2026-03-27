package pl.tomaszqw.exercism;

public class CarsAssemble {
    private static final int PRODUCED_CARS_PER_HOUR = 221;

    public double productionRatePerHour(int speed) {
        return speed * PRODUCED_CARS_PER_HOUR * successRate(speed);
    }

    public int workingItemsPerMinute(int speed) {
        return (int) (productionRatePerHour(speed) / 60);
    }

    private double successRate(int speed) {
        if (speed <= 4) return 1.0;
        if (speed <= 8) return 0.9;
        if (speed == 9) return 0.8;
        if (speed == 10) return 0.77;

        throw new IllegalArgumentException("Invalid speed: " + speed);
    }
}
