package org.example;

import java.util.Scanner;

public class Calculator1 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("How much is your loan?");
        double p = scanner.nextInt();

        System.out.println("What is the annual interest rate of your loan?");
        float annIr = scanner.nextFloat();

        System.out.println("How many years is your loan?");
        double n = scanner.nextInt();
        System.out.println("Your loan is " + p + " with a annual rate of  " + annIr +
                " and " + n + " years long.");

        double monthIr = (annIr / 12) / 100;
        double monthPay = (n * 12);

        double monthlyPay = p * ((monthIr * Math.pow(1 + monthIr, monthPay)) /
                (Math.pow(1 + monthIr, monthPay) - 1));
       System.out.println("Your monthly payment is " + monthlyPay + " each month.");


        double totalIr = (monthlyPay * monthPay) - p;
       System.out.println("The total interest rate is " + totalIr);
    }
}
