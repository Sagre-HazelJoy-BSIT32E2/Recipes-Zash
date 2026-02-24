package com.codewithhazel;

import java.security.Principal;
import java.text.NumberFormat;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        // LoanAmount
        Scanner scanner = new Scanner(System.in);
        System.out.print("Principal: ");
        int amount = scanner.nextInt();
        //System.out.println("Mortgage:"+ amount);

        // annual interest
        final int percentage = 100;
        final int monthly = 12;

        System.out.print("Annual Interest Rate: ");
        double annualRate = scanner.nextDouble();
        double monthlyRate = (annualRate / percentage) / monthly;

        //Period Years
        System.out.print("Period (Years): ");
        int period = scanner.nextInt();
        int numOfPayment = period * monthly;

        double mortgage = amount * ((monthlyRate * (Math.pow(1 + monthlyRate, numOfPayment))) / (((Math.pow(1 + monthlyRate, numOfPayment)) - 1)));
        NumberFormat currency = NumberFormat.getCurrencyInstance();
        String dollar = currency.format(mortgage);
        System.out.println("Mortgage:" + dollar + mortgage);





    }
}