package pl.tomaszqw.exercism;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ProteinTranslator {

    private static final Map<String, List<String>> AMINO_ACID_CODON_CORRESPONDENCE =
            Map.of(
                    "Methionine", List.of("AUG"),
                    "Phenylalanine", List.of("UUU", "UUC"),
                    "Leucine", List.of("UUA", "UUG"),
                    "Serine", List.of("UCU", "UCC", "UCA", "UCG"),
                    "Tyrosine", List.of("UAU", "UAC"),
                    "Cysteine", List.of("UGU", "UGC"),
                    "Tryptophan", List.of("UGG"),
                    "STOP", List.of("UAA", "UAG", "UGA")
            );


    List<String> translate(String rnaSequence) {
        if (rnaSequence == null || rnaSequence.isEmpty()) return List.of();

        List<String> listOfCodon = new ArrayList<>();

        for (int i = 0; i < rnaSequence.length(); i += 3) {
            if (i + 3 > rnaSequence.length())
                throw new IllegalArgumentException("Invalid codon");
            String currentCodon = rnaSequence.substring(i, i + 3);
            if (AMINO_ACID_CODON_CORRESPONDENCE.get("STOP").contains(currentCodon))
                break;
            listOfCodon.add(currentCodon);
        }

        return listOfCodon.stream()
                .map(codon -> AMINO_ACID_CODON_CORRESPONDENCE.entrySet().stream()
                        .filter(entry -> entry.getValue().contains(codon))
                        .map(Map.Entry::getKey)
                        .findFirst()
                        .orElseThrow(() -> new IllegalArgumentException("Invalid codon")))
                .toList();
    }
}
