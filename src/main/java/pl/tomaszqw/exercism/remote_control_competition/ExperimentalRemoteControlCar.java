package pl.tomaszqw.exercism.remote_control_competition;

public class ExperimentalRemoteControlCar implements RemoteControlCar {
    private final int distanceInOneIteration = 20;
    private int distanceTravelled;

    public ExperimentalRemoteControlCar() {
        this.distanceTravelled = 0;
    }

    public void drive() {
        distanceTravelled += distanceInOneIteration;
    }

    public int getDistanceTravelled() {
        return distanceTravelled;
    }
}
