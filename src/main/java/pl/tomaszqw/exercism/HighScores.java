package pl.tomaszqw.exercism;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class HighScores {
    private List<Integer> highScores;

    public HighScores(List<Integer> highScores) {
        this.highScores = highScores;
    }

    List<Integer> scores() {
        return highScores;
    }

    Integer latest() {
        return highScores.get(highScores.size() - 1);
    }

    Integer personalBest() {
        return getSortedHighScores().get(0);
    }

    List<Integer> personalTopThree() {
        List<Integer> sorted = getSortedHighScores();
        return getSortedHighScores().subList(0, Math.min(3, sorted.size()));
    }

    List<Integer> getSortedHighScores() {
        List<Integer> sorted = new ArrayList<>(highScores);
        sorted.sort(Comparator.reverseOrder());
        return sorted;
    }
}
