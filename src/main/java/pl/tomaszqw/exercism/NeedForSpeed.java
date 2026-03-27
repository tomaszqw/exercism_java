package pl.tomaszqw.exercism;

public class NeedForSpeed {
    private final int speed;
    private final int batteryDrain;
    int distanceDriven;
    int batteryStatus;

    NeedForSpeed(int speed, int batteryDrain) {
        this.speed = speed;
        this.batteryDrain = batteryDrain;
        this.distanceDriven = 0;
        this.batteryStatus = 100;
    }

    public int getBatteryDrain() {
        return batteryDrain;
    }

    public int getBatteryStatus() {
        return batteryStatus;
    }

    public int getSpeed() {
        return speed;
    }

    public boolean batteryDrained() {
        return batteryStatus < batteryDrain;
    }

    public void drive() {
        if (!batteryDrained()) {
            distanceDriven += speed;
            batteryStatus -= batteryDrain;
        }
    }

    public static NeedForSpeed nitro() {
        return new NeedForSpeed(50, 4);
    }
}

class RaceTrack {
    int distance;

    RaceTrack(int distance) {
        this.distance = distance;
    }

    public boolean canFinishRace(NeedForSpeed car) {
        int steps = car.getBatteryStatus() / car.getBatteryDrain();
        return distance <= steps * car.getSpeed();
    }
}