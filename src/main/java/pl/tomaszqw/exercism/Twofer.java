package pl.tomaszqw.exercism;

public class Twofer {
    public String twofer(String name) {
        String nameToUse = (name == null || name.isEmpty()) ? "you" : name;
        return "One for " + nameToUse + ", one for me.";
    }
}
