package core.java;

public class Lab74_DoWhileLoop_PracticeEx {
    //Print the sum of numbers from 1-100 using do-while loop
    public static void main(String[] args) {
        int num = 1;
        int sum = 0;

        do {
            sum = sum + num;
            num++;
        } while (num <= 100);

        System.out.println("Sum = " + sum);
    }
}
