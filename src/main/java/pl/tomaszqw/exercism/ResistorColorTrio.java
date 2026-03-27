package pl.tomaszqw.exercism;

import java.math.BigInteger;

public class ResistorColorTrio {
    private static final String resistorColors[] =
            {"black", "brown", "red", "orange", "yellow", "green", "blue", "violet", "grey", "white"};

    private static final BigInteger GIGA = BigInteger.valueOf(1000000000);
    private static final BigInteger MEGA = BigInteger.valueOf(1000000);
    private static final BigInteger KILO = BigInteger.valueOf(1000);

    String label(String[] colors) {
        BigInteger valueInOhms = value(colors);
        if (valueInOhms.equals(BigInteger.ZERO)) return "0 ohms";
        if (valueInOhms.remainder(GIGA).equals(BigInteger.ZERO)) return valueInOhms.divide(GIGA) + " gigaohms";
        if (valueInOhms.remainder(MEGA).equals(BigInteger.ZERO)) return valueInOhms.divide(MEGA) + " megaohms";
        if (valueInOhms.remainder(KILO).equals(BigInteger.ZERO)) return valueInOhms.divide(KILO) + " kiloohms";
        return valueInOhms + " ohms";
    }

    private BigInteger value(String[] colors) {
        if (colors.length < 3) {
            throw new IllegalArgumentException("At least two colors required");
        }
        return BigInteger.valueOf(colorCode(colors[0]) * 10 + colorCode(colors[1]))
                .multiply(BigInteger.TEN.pow(colorCode(colors[2])));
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
