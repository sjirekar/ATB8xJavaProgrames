package core.java;

public class Lab70_ForLoop_FizzBuzz_PracticeEx {
    public static void main(String[] args) {
        //Write the program to print the numbers from 1-100;
        //However for multiples of 3 and 5:Print FizzBuzz
        //For Multiples of 3: Print Fizz
        //For Multiples of 5: Print Buzz
        for (int i = 1; i <=100 ; i++) {
            if (i%3==0 && i%5==0)
            {
                System.out.println("FizzBuzz");
            } else if (i%3==0) {
                System.out.println("Fizz");
            }
            else if (i%5==0){
                System.out.println("Buzz");
            }else {
                System.out.println("Number: " +i);
            }

        }
    }
}
