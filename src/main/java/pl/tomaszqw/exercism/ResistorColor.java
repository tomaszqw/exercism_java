package pl.tomaszqw.exercism;

public class ResistorColor {

    private static final String resistorColors[] =
            {"black", "brown", "red", "orange", "yellow", "green", "blue", "violet", "grey", "white"};

    int colorCode(String color) {
        for (int i = 0; i < resistorColors.length; i++) {
            if (resistorColors[i].equals(color)) {
                return i;
            }
        }
        throw new IllegalArgumentException("Color does not exist: " + color);
    }

    String[] colors() {
        return resistorColors;
    }
}
