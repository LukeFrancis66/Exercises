package uk.gov.ch.training;

// Course 2.2: try/catch/finally, checked vs unchecked, custom exceptions
public class ExceptionsDemo {

    static void requireAdult(int age) {
        if (age < 18) {
            throw new InvalidAgeException(age, 18);
        }
    }

    // Checked exceptions (like IOException) MUST be caught or declared with "throws".
    // Unchecked ones (RuntimeException and subclasses) need neither.
    static int parse(String text) {
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) { // unchecked, but we choose to handle it
            System.out.println("Not a number: '" + text + "'");
            return 0;
        } finally {
            System.out.println("finally always runs, even after return");
        }
    }

    public static void main(String[] ignoredArgs) {
        System.out.println(parse("42"));
        System.out.println(parse("forty-two"));

        try {
            System.out.println(new Calculator().divide(1, 0));
        } catch (ArithmeticException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        try {
            requireAdult(15);
        } catch (InvalidAgeException e) {
            System.out.println(e.getMessage() + " (age=" + e.getAge() + ")");
        }

        // Multi-catch, and the exception hierarchy: catch the most specific type first
        try {
            Object o = "text";
            Integer wrong = (Integer) o;
            System.out.println(wrong);
        } catch (ClassCastException | ArithmeticException e) {
            System.out.println("Caught " + e.getClass().getSimpleName());
        }
    }

}
