package pl.tomaszqw.exercism;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class DialingCodes {

    private final Map<Integer, String> internationalDialingNumbers;

    DialingCodes() {
        internationalDialingNumbers = new HashMap<>();
    }

    public Map<Integer, String> getCodes() {
        return Map.copyOf(internationalDialingNumbers);
    }

    public void setDialingCode(Integer code, String country) {
        if (internationalDialingNumbers.containsKey(code)) {
            internationalDialingNumbers.replace(code, country);
        } else internationalDialingNumbers.put(code, country);
    }

    public String getCountry(Integer code) {
        return internationalDialingNumbers.get(code);
    }

    public void addNewDialingCode(Integer code, String country) {
        if (!internationalDialingNumbers.containsKey(code)
                && !internationalDialingNumbers.containsValue(country)) {
            internationalDialingNumbers.put(code, country);
        }
    }

    public Integer findDialingCode(String country) {
        return internationalDialingNumbers.entrySet().stream()
                .filter(entry -> Objects.equals(entry.getValue(), country))
                .map(Map.Entry::getKey)
                .findFirst().orElse(null);
    }

    public void updateCountryDialingCode(Integer code, String country) {
        if (internationalDialingNumbers.containsValue(country)) {
            internationalDialingNumbers.entrySet()
                    .removeIf(entry -> entry.getValue().equals(country));
        }

        internationalDialingNumbers.put(code, country);
    }
}
