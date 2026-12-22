package core.java;

public class Lab_30_IfElse_PracticeEx {
    public static void main(String[] args) {
        //Grade Calculator
        //Write a program that calculate and displays grade based on the marks
        //A : 90-100;
        //B : 80-89;
        //A : 70-79;
        //A : 60-69;
        //A : 0-59;
        int marks = 93;
        if (marks<0 || marks>100) {
            System.out.println("Invalid Marks");
        } else if (marks>=90) {
            System.out.println("A");
        }else if (marks>=80) {
            System.out.println("B");
        } else if (marks>=70) {
            System.out.println("C");
        }else if (marks>=60) {
            System.out.println("D");
        }else {
            System.out.println("F");
        }
    }
}
