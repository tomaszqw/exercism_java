package pl.tomaszqw.exercism;

import java.util.ArrayList;
import java.util.List;

public class SqueakyClean {

    static final char[][] leetspeak = {{'4', 'a'}, {'3', 'e'}, {'0', 'o'}, {'1', 'l'}, {'7', 't'}};

    static String clean(String identifier) {
        String finalString = identifier;
        finalString = replaceSpaces(finalString);
        finalString = convertKebabToCamelCase(finalString);
        finalString = replaceLeetspeak(finalString);
        finalString = omitNotLetters(finalString);
        return finalString;
    }

    private static String replaceSpaces(String identifier) {
        return identifier.replace(" ", "_");
    }

    private static String convertKebabToCamelCase(String identifier) {
        StringBuilder sb = new StringBuilder(identifier);

        int index;
        while ((index = sb.indexOf("-")) != -1) {
            sb.deleteCharAt(index);

            if (index < sb.length()) {
                sb.setCharAt(index, Character.toUpperCase(sb.charAt(index)));
            }
        }
        return sb.toString();
    }

    private static String replaceLeetspeak(String identifier) {
        StringBuilder sb = new StringBuilder(identifier);

        for (int i = 0; i < sb.length(); i++) {
            for (int l = 0; l < leetspeak.length; l++) {
                if (sb.charAt(i) == leetspeak[l][0]) {
                    sb.setCharAt(i, leetspeak[l][1]);
                    break;
                }
            }
        }
        return sb.toString();
    }

    private static String omitNotLetters(String identifier) {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < identifier.length(); i++) {
            char c = identifier.charAt(i);
            if (Character.isLetter(c) || c == '_') {
                sb.append(c);
            }
        }

        return sb.toString();
    }

}
