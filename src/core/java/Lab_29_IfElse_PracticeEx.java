package core.java;

public class Lab_29_IfElse_PracticeEx {
    public static void main(String[] args) {
        int num1 = 15;
        int num2 = 45;
        if(num1>num2)
        {
            System.out.println("Number 1 is greater: " +num1);
        } else if (num2>num1) {
            System.out.println("Number 2 is greater: " +num2);
        }else {
            System.out.println("Number 1 and Number 2 are Equal");
        }
    }
}
