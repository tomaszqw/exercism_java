package pl.tomaszqw.exercism;

public class ResistorColorDuo {
    private static final String resistorColors[] =
            {"black", "brown", "red", "orange", "yellow", "green", "blue", "violet", "grey", "white"};

    int value(String[] colors) {
        if (colors.length < 2) {
            throw new IllegalArgumentException("At least two colors required");
        }
        return colorCode(colors[0]) * 10 + colorCode(colors[1]);
    }

    private int colorCode(String color) {
        for (int i = 0; i < resistorColors.length; i++) {
            if (resistorColors[i].equals(color)) {
                return i;
            }
        }
        throw new IllegalArgumentException("Color does not exist: " + color);
    }
}
