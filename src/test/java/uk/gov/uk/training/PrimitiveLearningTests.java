package uk.gov.uk.training;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

// Learning tests for Primitives (course 1.2): instead of printing results, we assert what Java does.
// No production code is under test here: the "system under test" is the Java language itself.
// JUnit topics: assertEquals with a delta for doubles, assertNotEquals, @CsvSource
public class PrimitivesLearningTests {

    @Test
    public void integerTypesHaveFixedRanges() {
        assertEquals(-128, Byte.MIN_VALUE);
        assertEquals(127, Byte.MAX_VALUE);
        assertEquals(2_147_483_647, Integer.MAX_VALUE); // underscores make long literals readable
    }

    @Test
    public void overflowWrapsAroundSilently() {
        int big = Integer.MAX_VALUE;
        assertEquals(Integer.MIN_VALUE, big + 1); // no error, just a wrong answer
    }

    @Test
    public void addExactFailsLoudlyInsteadOfOverflowing() {
        assertThrows(ArithmeticException.class, () -> Math.addExact(Integer.MAX_VALUE, 1));
    }

    // Each row is "expression result" pairs: a table of facts is a natural fit for @CsvSource
    @ParameterizedTest
    @CsvSource({
            "7, 2, 3, 1",
            "-7, 2, -3, -1", // division truncates towards zero, so the remainder keeps the sign of the dividend
            "6, 3, 2, 0"
    })
    public void integerDivisionTruncatesAndRemainderKeepsSign(int dividend, int divisor, int quotient, int remainder) {
        assertEquals(quotient, dividend / divisor);
        assertEquals(remainder, dividend % divisor);
    }

    @Test
    public void oneDoubleOperandMakesTheDivisionFloatingPoint() {
        assertEquals(3, 7 / 2);
        assertEquals(3.5, 7 / 2.0);
    }

    @Test
    public void narrowingCastsLoseInformation() {
        assertEquals(9, (int) 9.99); // the cast truncates
        assertEquals(10, Math.round(9.99)); // rounding is a method call, and returns a long
        assertEquals(0, (int) (1L << 40)); // the high bits are simply dropped
    }

    @Test
    public void charIsANumberToo() {
        char c = 'A';
        assertEquals(65, (int) c);
        assertEquals('B', (char) (c + 1));
    }

    @Test
    public void floatingPointCannotRepresentMostDecimalsExactly() {
        double sum = 0.1 + 0.2;
        assertNotEquals(0.3, sum); // never compare doubles with ==
        assertEquals(0.3, sum, 1e-9); // the third argument is the tolerance ("delta")
    }

    @Test
    public void andAndOrShortCircuit() {
        int zero = 0;
        // The right-hand side would throw ArithmeticException, but it is never evaluated
        assertFalse(zero != 0 && 10 / zero > 1);
        assertTrue(zero == 0 || 10 / zero > 1);
    }
}
