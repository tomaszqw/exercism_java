package pl.tomaszqw.exercism;

public class BirdWatcher {

    private final int[] birdsPerDay;

    public BirdWatcher(int[] birdsPerDay) {
        this.birdsPerDay = birdsPerDay.clone();
    }

    public int[] getLastWeek() {
        return birdsPerDay.clone();
    }

    public int getToday() {
        if (birdsPerDay.length == 0) return 0;

        return birdsPerDay[birdsPerDay.length - 1];
    }

    public void incrementTodaysCount() {
        birdsPerDay[birdsPerDay.length - 1]++;
    }

    public boolean hasDayWithoutBirds() {
        for (int day : birdsPerDay) {
            if (day == 0) return true;
        }

        return false;
    }

    public int getCountForFirstDays(int numberOfDays) {
        int daysToCount = Math.min(numberOfDays, birdsPerDay.length);

        int sumOfBirds = 0;
        for (int i = 0; i < daysToCount; i++) {
            sumOfBirds += birdsPerDay[i];
        }
        return sumOfBirds;
    }

    public int getBusyDays() {
        int busyDays = 0;
        for (int day : birdsPerDay) {
            if (day >= 5) busyDays++;
        }
        return busyDays;
    }
}
