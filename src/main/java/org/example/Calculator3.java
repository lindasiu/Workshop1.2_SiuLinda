package org.example;

import java.util.Scanner;

public class Calculator3 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        //monthly payout amount= pmt
        System.out.println("What is your monthly payout amount?");
        double pmt = scanner.nextDouble();

        //r = annual interest rate
        System.out.println("What is the expected interest rate?");
        double r = scanner.nextDouble();
        //t is numbers of year to payout
        System.out.println("Number of years to payout?");
        double t = scanner.nextDouble();

        double monthlyIr = (r / 100) / 12;


        double totalMonPay = t * 12;

        double pv = pmt * ((1 - Math.pow(1 + monthlyIr , -totalMonPay)) / monthlyIr);
        System.out.println("The present value you need to invest is $" + pv + " today.");










    }
}
