package core.java;

import java.util.Scanner;

public class Lab72_IfLoopLeapYear_PracticeEx {
    //A year is a leap year if:
    //
    //It is divisible by 400, OR
    //It is divisible by 4 but NOT by 100.
    //Leap Year = Divisible by 400 OR (Divisible by 4 AND Not divisible by 100)

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter input Year: ");
        int year = sc.nextInt();
        if (year%400==0 || year%4==0 && year%100!=0)
        {
            System.out.println(year+" > is Leap Year");
        }else {
            System.out.println(year+ " > is not Leap year");
        }

    }
}
