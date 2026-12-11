package uk.gov.uk.training;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

// Learning tests for StringsDemo (course 1.3)
// JUnit topics: assertSame/assertNotSame (identity) vs assertEquals (content), assertArrayEquals, @ValueSource
public class StringsLearningTests {

    @Test
    public void equalsComparesContentButDoubleEqualsComparesReferences() {
        String a = "hello";
        String b = "hel" + "lo"; // compile-time constant, same interned object
        String c = new String("hello"); // a brand new object

        assertSame(a, b); // assertSame uses ==
        assertNotSame(a, c);
        assertEquals(a, c); // assertEquals uses equals()
    }

    @Test
    public void stringsAreImmutable() {
        String a = "hello";
        a.toUpperCase(); // the result is thrown away...
        assertEquals("hello", a); // ...and the original never changes

        String upper = a.toUpperCase(); // you must keep the NEW string
        assertEquals("HELLO", upper);
    }

    @Test
    public void stringBuilderIsMutable() {
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= 5; i++) {
            sb.append(i).append(i < 5 ? "," : "");
        }
        assertEquals("1,2,3,4,5", sb.toString());

        sb.reverse(); // unlike String, this changes the builder itself
        assertEquals("5,4,3,2,1", sb.toString());
    }

    @Test
    public void formatPadsAndAligns() {
        assertEquals("|   right|left    |00042|", String.format("|%8s|%-8s|%05d|", "right", "left", 42));
        // Decimal separators depend on the locale ("99,5" in Italy), so tests should
        // fix one
        assertEquals("Ada is 36 and 99.5% done",
                String.format(Locale.ROOT, "%s is %d and %.1f%% done", "Ada", 36, 99.5));
    }

    @Test
    public void regexReplaceAll() {
        // "\\s+" is a regular expression meaning "one or more whitespace characters"
        assertEquals("a_b_c", "a   b \t c".replaceAll("\\s+", "_"));
    }

    // @ValueSource runs the same test once per value
    @ParameterizedTest
    @ValueSource(strings = {"SC123456", "NI000301", "AB999999"})
    public void matchesChecksTheWholeString(String number) {
        assertTrue(number.matches("[A-Z]{2}\\d{6}"));
        assertFalse((number + "!").matches("[A-Z]{2}\\d{6}")); // matches() needs the WHOLE string to match
    }

    @Test
    public void splitAndJoin() {
        String[] parts = "one,two,three".split(",");
        assertArrayEquals(new String[]{"one", "two", "three"}, parts); // assertEquals on arrays would compare
        // references!
        assertEquals("one | two | three", String.join(" | ", parts));
    }

    public static int[] EasterDate(int year) {

        int a = year % 19;
        int b = (int) Math.floor(year / 100.0);
        int c = year % 100;
        int d = (int) Math.floor(b / 4.0);
        int e = b % 4;
        int f = (int) Math.floor((b + 8) / 25.0);
        int g = (int) Math.floor((b - f + 1) / 3.0);
        int h = (19 * a + b - d - g + 15) % 30;
        int s = (int) Math.floor(c / 4.0);
        int k = c % 4;
        int q = (32 + 2 * e + 2 * s - h - k) % 7;
        int m = (int) Math.floor((a + 11 * h + 22 * q) / 451.0);

        int month = (int) Math.floor((h + q - 7 * m + 114) / 31.0);
        int day = ((h + q - 7 * m + 114) % 31) + 1;

        if (year < 1582 || year > 2999) {
            throw new IllegalArgumentException("Invalid date");
        }
        return new int[0];
    }
}