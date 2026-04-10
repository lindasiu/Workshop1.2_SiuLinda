package org.example;

import java.util.Scanner;

public class Calculator2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //p is initial deposit
        System.out.println("How much would you like to deposit?");
        double p = scanner.nextDouble();

        //annual interest rate = r
        System.out.println("What is your annual rate?");
        double r = scanner.nextDouble();
        //t number of years
        System.out.println("How many years?");
        double t = scanner.nextDouble();

        //daily interest rate = daiIr
        double daiIr = (r / 100);

        //FV= future value
        double fv = p * Math.pow((1 + daiIr / 365) , (365 * t));

        double totInt = fv - p;

        System.out.println("Your future value will be $" + fv);
        System.out.println("Your total interest earned is $" + totInt);



    }
}
