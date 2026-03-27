package pl.tomaszqw.exercism;

import java.util.Map;

public class RnaTranscription {

    private final Map<Character, Character> dictionary = Map.of(
            'G', 'C',
            'C', 'G',
            'T', 'A',
            'A', 'U');

    String transcribe(String dnaStrand) {
        StringBuilder result = new StringBuilder();

        for (char c : dnaStrand.toUpperCase().toCharArray()) {
            Character mapped = dictionary.get(c);
            if (mapped != null) {
                result.append(mapped);
            } else {
                result.append(c);
            }
        }

        return result.toString();
    }
}
