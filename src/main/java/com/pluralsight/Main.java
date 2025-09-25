package com.pluralsight;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scannerCalc = new Scanner(System.in);

        System.out.println("What is the first number: ");
        float firstNumber = scannerCalc.nextFloat();

        System.out.println("What us the second number: ");
        float secondNumber = scannerCalc.nextFloat();
        scannerCalc.nextLine();

        System.out.println("Possible Calculators: \n (A)dd \n (S)ubtract \n (M)ultiply \n (D)ivide");
        System.out.println("Please select an option: ");
        scannerCalc.nextLine();

        float result = firstNumber * secondNumber;
        System.out.println("The Result is: " + result);

    }
}
