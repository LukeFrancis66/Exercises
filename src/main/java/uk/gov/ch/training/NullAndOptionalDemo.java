package uk.gov.ch.training;


import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

// Course 2.1: null, NullPointerException and Optional
public class NullAndOptionalDemo {

    // Old way: "not found" is signalled with null, and nothing forces the caller to check
    static String findOrNull(List<String> words, String prefix) {
        for (String word : words) {
            if (word.startsWith(prefix)) {
                return word;
            }
        }
        return null;
    }

    // Better: the return type itself says "there may be no result"
    static Optional<String> find(List<String> words, String prefix) {
        return words.stream().filter(w -> w.startsWith(prefix)).findFirst();
    }

    static String describe(String word) {
        // Fail fast with a clear message, close to the cause, instead of a vague NPE later on
        Objects.requireNonNull(word, "word must not be null");
        return word + " has " + word.length() + " letters";
    }

    public static void main(String[] ignoredArgs) {
        List<String> words = List.of("apple", "banana", "cherry");

        String missing = findOrNull(words, "z");
        try {
            System.out.println(missing.length()); // NullPointerException: read the message and stack trace
        } catch (NullPointerException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        System.out.println(find(words, "b").map(String::length).orElse(-1));
        System.out.println(find(words, "z").map(String::length).orElse(-1));
        find(words, "c").ifPresent(w -> System.out.println("Found " + w));

        // The JDK uses the old way too: Map.get returns null for a missing key
        Map<String, String> capitals = Map.of("Italy", "Rome", "France", "Paris");
        System.out.println(capitals.get("Spain"));
        System.out.println(capitals.getOrDefault("Spain", "unknown"));
        System.out.println(Optional.ofNullable(capitals.get("Spain")).orElse("unknown")); // wrapping a nullable result

        try {
            describe(null);
        } catch (NullPointerException e) {
            System.out.println("Caught: " + e.getMessage());
        }
    }

}
