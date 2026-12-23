package core.java;

import java.util.Scanner;

public class Lab_43_CalculatorUsingSwitchStatement_PracticeEx {
    public static void main(String[] args) {
        ////Perform addition, subtraction, multiplication, and division based on user input.
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first number: ");
        int num1 = sc.nextInt();
        System.out.println("Enter second number ");
        int num2 = sc.nextInt();
        System.out.println("Enter the operator: (+,-,*,/)");
        char operator = sc.next().charAt(0);
        switch (operator)
        {
            case '+':
                System.out.println("Result: " +(num1+num2));
                break;
            case '-':
                System.out.println("Result: " +(num1-num2));
                break;
            case '*':
                System.out.println("Result: " +(num1*num2));
                break;
            case '/':
                if (num2!=0)
                {
                    System.out.println("Result: " +(num1/num2));
                }
                else {
                    System.out.println("Result: Cannot divide by 0 ");
                }
                break;
            default:
                System.out.println("Invalid Operator");
        }
        sc.close();
    }
}
