package core.java;

public class Lab67_FactorialOfNoUsingForLoop_PracticeEx {
    public static void main(String[] args) {
        //Factorial of number using For loop
        int n =5;
        int fact = 1;
        for (int i = 1; i <=n ; i++) {
            fact =fact*i;
        }
        System.out.println("Factorial of Number:5 is: " +fact);
    }
}
