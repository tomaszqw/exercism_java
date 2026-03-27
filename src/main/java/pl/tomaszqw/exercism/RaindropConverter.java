package pl.tomaszqw.exercism;

public class RaindropConverter {

    private static final String DIVISIBLE_BY_3_WORD = "Pling";
    private static final String DIVISIBLE_BY_5_WORD = "Plang";
    private static final String DIVISIBLE_BY_7_WORD = "Plong";

    String convert(int number) {
        StringBuilder result = new StringBuilder();

        if (number % 3 == 0) result.append(DIVISIBLE_BY_3_WORD);
        if (number % 5 == 0) result.append(DIVISIBLE_BY_5_WORD);
        if (number % 7 == 0) result.append(DIVISIBLE_BY_7_WORD);

        return result.isEmpty() ? String.valueOf(number) : result.toString();
    }
}
