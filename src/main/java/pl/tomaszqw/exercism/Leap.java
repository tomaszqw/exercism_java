package pl.tomaszqw.exercism;

public class Leap {
    boolean isLeapYear(int year) {
        boolean isDividedByFour = (year % 4 == 0);
        boolean isDividedByHundred = (year % 100 == 0);
        boolean isDividedByFourHundred = (year % 400 == 0);

        return isDividedByFourHundred || (isDividedByFour && !isDividedByHundred);
    }
}
