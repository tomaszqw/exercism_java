package pl.tomaszqw.exercism;

public class Acronym {
    private final String phrase;

    Acronym(String phrase) {
        this.phrase = phrase.trim();
    }

    String get() {
        if (phrase.isEmpty()) return "";
        StringBuilder acronym = new StringBuilder();
        acronym.append(Character.toUpperCase(phrase.charAt(0)));
        for (int i = 1; i < phrase.length(); i++) {
            char current = phrase.charAt(i);
            char previous = phrase.charAt(i - 1);

            if (Character.isLetter(current) &&
                    (previous == ' ' || previous == '_' || previous == '-')) {
                acronym.append(Character.toUpperCase(current));
            }
        }
        return acronym.toString();
    }
}
