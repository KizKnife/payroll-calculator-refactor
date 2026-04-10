package com.pluralsight;

import java.util.Scanner;

public class PayrollCalculator {
    public static void main(String[] args) {
        // User input name
        System.out.print("Enter the name: ");
        String name = name();

        // User input # hours worked
        System.out.print("Enter # hours worked: ");
        float hoursWorked = numHoursWorked();

        // User input pay rate
        System.out.print("Enter pay rate: ");
        float payRate = payRate();

        // Calculate gross pay
        double grossPay = grossPay(hoursWorked, payRate);

        // Prints statement
        statement(name, hoursWorked, payRate, grossPay);

        // Calculate overpay
        statementOverpay(hoursWorked, payRate, grossPay);
    }

    // Name function
    public static String name() {
        Scanner scanner = new Scanner(System.in);
        return scanner.next();
    }

    // # Hours worked function
    public static Float numHoursWorked() {
        Scanner scanner = new Scanner(System.in);
        while (!scanner.hasNextFloat()) {
            System.out.println("Invalid input. Please enter a valid number.");
            scanner.next();
            System.out.print("Enter # hours worked: ");
        }
        return scanner.nextFloat();
    }

    // Pay rate function
    public static float payRate() {
        Scanner scanner = new Scanner(System.in);
        while (!scanner.hasNextFloat()) {
            System.out.println("Invalid input. Please enter a valid number.");
            scanner.next();
            System.out.print("Enter pay rate: ");
        }
        return scanner.nextFloat();
    }

    // Gross pay function
    public static double grossPay(float hoursWorked, float payRate) {
        return hoursWorked * payRate;
    }

    // Statement function
    public static void statement(String name, float hoursWorked, float payRate, double grossPay) {
        System.out.printf(
                "%nEmployee name: %s%n" +
                "Hours worked: %.2f hours%n" +
                "Pay Rate: $%.2f/hr%n" +
                "Gross Pay: $%.2f%n",
                name, hoursWorked, payRate, grossPay);
    }

    // Overpay statement
    public static void statementOverpay(float hoursWorked, float payRate, double grossPay) {
        if (hoursWorked > 40) {
            System.out.printf(
                    "%nOvertime achieved!%n" +
                            "Calculating pay...%n%n");
            double overtimePay = (hoursWorked - 40) * (payRate * 1.5);
            System.out.printf(
                    "Overtime pay: $%.2f%n" +
                            "Total gross pay: $%.2f%n",
                    overtimePay, grossPay + overtimePay);
        }
    }
}
