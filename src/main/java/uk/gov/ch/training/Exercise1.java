package uk.gov.ch.training;


/*- Ask for a year between 1582 and 2999 - keep on asking until it is in the range
- Calculate Easter and print out the result
- Ask the user if they want to do this again - repeat from start or exit accordingly
 */


import java.util.Scanner;

public class Exercise1 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean choice;

        do {
            System.out.println("Please enter a year between 1582 and 2999: ");
            int year = scanner.nextInt();

            int[] date = EasterDate(year);
            System.out.println(date[2] + "/" + date[1] + "/" + date[0]);

            System.out.println("Would you like to do this again? Please say yes or no ");
            choice = scanner.next().equalsIgnoreCase("yes");

        } while (choice);
    }

    public static int[] EasterDate(int year) {
        if (year < 1582 || year > 2999) {
            throw new IllegalArgumentException("Year must be between 1582 and 2999.");
        }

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

        return new int[] { year, month, day };
    }
}
