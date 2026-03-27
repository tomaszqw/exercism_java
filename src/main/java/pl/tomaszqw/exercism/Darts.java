package pl.tomaszqw.exercism;

public class Darts {
    int score(double xOfDart, double yOfDart) {
        double radius = getRadius(xOfDart, yOfDart);
        if (radius <= 1) return 10;
        if (radius <= 5) return 5;
        if (radius <= 10) return 1;

        return 0;
    }

    private double getRadius(double xOfDart, double yOfDart){
        return Math.sqrt(Math.pow(xOfDart, 2) + Math.pow(yOfDart, 2));
    }
}
