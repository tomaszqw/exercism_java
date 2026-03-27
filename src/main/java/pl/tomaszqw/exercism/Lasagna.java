package pl.tomaszqw.exercism;

public class Lasagna {

    public final int EXPECTED_TIME_IN_OVEN = 40;
    public final int TIME_FOR_PREPARING_SINGLE_LASAGNE_LAYER = 2;

    public int expectedMinutesInOven() {
        return EXPECTED_TIME_IN_OVEN;
    }

    public int remainingMinutesInOven(int bakingTime) {
        return (expectedMinutesInOven() - bakingTime);
    }

    public int preparationTimeInMinutes(int numberOfLasagnaLayers) {
        return (numberOfLasagnaLayers * TIME_FOR_PREPARING_SINGLE_LASAGNE_LAYER);
    }

    public int totalTimeInMinutes(int numberOfLayers, int timeInOvenAlready) {
        return (preparationTimeInMinutes(numberOfLayers) + timeInOvenAlready);
    }

}
