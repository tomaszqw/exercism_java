package pl.tomaszqw.exercism;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

public class PangramChecker {
    public static final int NUMBER_OF_LETTERS_IN_ALPHABET = 26;

    public boolean isPangram(String input) {
        String result = input.toLowerCase();
        Set<Character> uniqueLetters = new HashSet<>();

        for (char currentChar : result.toCharArray()) {
            if (Character.isLetter(currentChar)) {
                uniqueLetters.add(currentChar);
            }
        }

        return uniqueLetters.size() == NUMBER_OF_LETTERS_IN_ALPHABET;
    }

    public boolean isPangramOneLine(String input) {
        return input.codePoints()
                .map(Character::toLowerCase)
                .filter(c -> c >= 'a' && c <= 'z')
                .boxed()
                .collect(Collectors.toSet())
                .size() == 26;
    }
}
