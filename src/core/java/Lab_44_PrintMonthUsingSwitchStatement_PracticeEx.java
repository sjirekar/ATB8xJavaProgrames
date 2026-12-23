package core.java;

import java.util.Scanner;

public class Lab_44_PrintMonthUsingSwitchStatement_PracticeEx {
    public static void main(String[] args) {
        ///Requirement: Accept an integer between 1 and 12 and print the corresponding month name.
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter month number from (1-12)");
        int month = sc.nextInt();
        switch (month)
        {
            case 1:
                System.out.println("January");
                break;
            case 2:
                System.out.println("February");
                break;
            case 3:
                System.out.println("March");
                break;
            case 4:
                System.out.println("April");
                break;
            case 5:
                System.out.println("May");
                break;
            case 6:
                System.out.println("June");
                break;
            case 7:
                System.out.println("July");
                break;
            case 8:
                System.out.println("August");
                break;
            case 9:
                System.out.println("September");
                break;
            case 10:
                System.out.println("October");
                break;
            case 11:
                System.out.println("November");
                break;
            case 12:
                System.out.println("December");
                break;
            default:
                System.out.println("Invalid Month Number");
                break;
        }
        sc.close();
    }
}
