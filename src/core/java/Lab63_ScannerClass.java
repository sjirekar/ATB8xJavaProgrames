package core.java;

import java.util.Scanner;

public class Lab63_ScannerClass {
    public static void main(String[] args) {
        //How to take the user unput:-> Using scanner class
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number: ");
        int num = sc.nextInt();
        System.out.println(num);
        System.out.println("----------");
        System.out.println("Enter the String: ");
        String name = sc.next();
        System.out.println(name);

    }
}
