package uk.gov.ch.training;


// A custom exception. Extending IllegalArgumentException makes it unchecked:
// callers are not forced to catch it, which suits programming errors like bad arguments.
public class InvalidAgeException extends IllegalArgumentException {
    private final int age;

    public InvalidAgeException(int age, int minimum) {
        super("Age " + age + " is below the minimum of " + minimum);
        this.age = age;
    }

    public int getAge() {
        return age;
    }
}
