package uk.gov.ch.training;

import java.util.Scanner;

public class Exercise2 {


    public static double squareRoot(double number) {

        Scanner scanner = new Scanner(System.in);
        double estimate = 1.0;

        if (number < 0) {
            throw new IllegalArgumentException("Please enter a positive number");
        }
        if (number == 0 || number == 1) {
            return number;
        }

        while (true) {
            estimate = (estimate + number / estimate) / 2;
            System.out.println(estimate);
            if (Math.abs(number - estimate * estimate) / 2 < 1e-10) {
                return estimate;
            }
        }
    }
}
