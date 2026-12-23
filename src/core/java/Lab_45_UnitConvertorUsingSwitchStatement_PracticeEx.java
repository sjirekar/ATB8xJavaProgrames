package core.java;

import java.util.Scanner;

public class Lab_45_UnitConvertorUsingSwitchStatement_PracticeEx {
    public static void main(String[] args) {
    //Requirement: Convert:
        //
        //Kilometers to miles
        //Miles to kilometers
        //Fahrenheit to Celsius
        //Celsius to Fahrenheit
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Kilometers to Miles");
        System.out.println("2. Miles to Kilometers");
        System.out.println("3. Fahrenheit to Celsius");
        System.out.println("4. Celsius to Fahrenheit");

        System.out.print("Enter your choice (1-4): ");
        int choice = sc.nextInt();

        System.out.print("Enter value: ");
        double value = sc.nextDouble();

        switch (choice) {
            case 1:
                System.out.println("Miles: " + (value * 0.621371));
                break;

            case 2:
                System.out.println("Kilometers: " + (value * 1.609344));
                break;

            case 3:
                System.out.println("Celsius: " + ((value - 32) * 5 / 9));
                break;

            case 4:
                System.out.println("Fahrenheit: " + ((value * 9 / 5) + 32));
                break;

            default:
                System.out.println("Invalid choice");
        }
        sc.close();
    }
}
