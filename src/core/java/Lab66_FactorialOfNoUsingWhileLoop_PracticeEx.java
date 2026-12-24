package core.java;

public class Lab66_FactorialOfNoUsingWhileLoop_PracticeEx {
    public static void main(String[] args) {
        int n = 5;
        int fact = 1;
        int i = 1;

        while (i <= n) {
            fact = fact * i;
            i++;
        }

        System.out.println("Factorial of Number:5 is: " +fact);
    }
}
