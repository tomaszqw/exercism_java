package pl.tomaszqw.exercism;

import java.util.ArrayList;
import java.util.List;

public class IsogramChecker {
    boolean isIsogram(String phrase) {
        List<Character> letters = new ArrayList<>();

        for (int i = 0; i < phrase.length(); i++) {
            char current = Character.toLowerCase(phrase.charAt(i));
            if (Character.isLetter(current)) {
                if (letters.contains(current)) return false;
                letters.add(current);
            }
        }
        return true;
    }
}
