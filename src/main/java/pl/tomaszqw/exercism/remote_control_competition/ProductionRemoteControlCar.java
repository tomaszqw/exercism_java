package pl.tomaszqw.exercism.remote_control_competition;

public class ProductionRemoteControlCar implements RemoteControlCar, Comparable<ProductionRemoteControlCar> {

    private final int distanceInOneIteration = 10;
    private int distanceTravelled;

    private int numberOfVictories;

    public ProductionRemoteControlCar() {
        this.distanceTravelled = 0;
    }

    public void drive() {
        distanceTravelled += distanceInOneIteration;
    }

    public int getDistanceTravelled() {
        return distanceTravelled;
    }

    public int getNumberOfVictories() {
        return numberOfVictories;
    }

    public void setNumberOfVictories(int numberOfVictories) {
        this.numberOfVictories = numberOfVictories;
    }

    @Override
    public int compareTo(ProductionRemoteControlCar c) {
        return Integer.compare(this.getNumberOfVictories(), c.getNumberOfVictories());
    }
}
