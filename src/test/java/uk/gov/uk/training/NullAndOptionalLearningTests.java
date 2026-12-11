package uk.gov.uk.training;


import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

// Learning tests for NullAndOptionalDemo (course 2.1)
// Uses only Strings, Lists and Maps, so it can be taught before writing our own classes
// JUnit topics: assertNull/assertNotNull, checking the exception message, assertTrue on Optional state
class NullAndOptionalLearningTests {

    private final List<String> words = List.of("apple", "banana", "cherry");

    @Test
    void oldWayReturnsNullWhenNotFound() {
        assertEquals("banana", NullAndOptionalDemo.findOrNull(words, "b"));
        assertNull(NullAndOptionalDemo.findOrNull(words, "z"));
    }

    @Test
    void theJdkUsesTheOldWayToo() {
        Map<String, String> capitals = Map.of("Italy", "Rome", "France", "Paris");
        assertNull(capitals.get("Spain")); // a missing key gives null, not an error
        assertEquals("unknown", capitals.getOrDefault("Spain", "unknown"));
    }

    @Test
    void usingANullReferenceThrowsAHelpfulNullPointerException() {
        String missing = NullAndOptionalDemo.findOrNull(words, "z");
        NullPointerException e = assertThrows(NullPointerException.class, () -> missing.length());
        // Since Java 14 the message says which call failed: read it before reading the stack trace
        assertTrue(e.getMessage().contains("String.length()"), e.getMessage());
    }

    @Test
    void optionalMakesAbsenceExplicit() {
        Optional<String> found = NullAndOptionalDemo.find(words, "b");
        Optional<String> notFound = NullAndOptionalDemo.find(words, "z");
        assertTrue(found.isPresent());
        assertTrue(notFound.isEmpty());
    }

    @Test
    void mapAndOrElseAvoidExplicitNullChecks() {
        assertEquals(6, NullAndOptionalDemo.find(words, "b").map(String::length).orElse(-1));
        assertEquals(-1, NullAndOptionalDemo.find(words, "z").map(String::length).orElse(-1));
    }

    @Test
    void ofNullableWrapsAResultThatMightBeNull() {
        Map<String, String> capitals = Map.of("Italy", "Rome");
        assertEquals("Rome", Optional.ofNullable(capitals.get("Italy")).orElse("unknown"));
        assertEquals("unknown", Optional.ofNullable(capitals.get("Spain")).orElse("unknown"));
    }

    @Test
    void ifPresentRunsOnlyWhenThereIsAValue() {
        List<String> seen = new ArrayList<>();
        NullAndOptionalDemo.find(words, "c").ifPresent(seen::add);
        NullAndOptionalDemo.find(words, "z").ifPresent(seen::add);
        assertEquals(List.of("cherry"), seen);
    }

    @Test
    void getOnAnEmptyOptionalIsJustAnotherFailure() {
        // orElseThrow() (or get()) brings back the problem Optional was meant to solve
        assertThrows(NoSuchElementException.class, () -> Optional.empty().orElseThrow());
    }

    @Test
    void requireNonNullFailsFastWithOurMessage() {
        NullPointerException e = assertThrows(NullPointerException.class, () -> NullAndOptionalDemo.describe(null));
        assertEquals("word must not be null", e.getMessage());
        assertEquals("apple has 5 letters", NullAndOptionalDemo.describe("apple"));
    }
}
