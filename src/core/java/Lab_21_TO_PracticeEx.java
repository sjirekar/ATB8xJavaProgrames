package core.java;

public class Lab_21_TO_PracticeEx {
    public static void main(String[] args) {
        // max between 3 number int a,b,c
        int a = 10, b = 30, c = 25;
        int max = a > b ? (a > c ? a : c) :
                (b > c ? b : c);
        System.out.println(max);
    //int a = 10, b = 30, c = 25;
        //        int max = a > b ? (a > c ? a : c) :
        //                (b > c ? b : c);
        //        System.out.println(max);

        //Step-by-Step Execution Table
        //Step	    Condition	        Result	        Action
        //1	        a > b → 10 > 30	    False ❌	    Go to b > c
        //2	        a > c	            Not checked	    Skipped
        //3	        b > c → 30 > 25	    True ✅	        Select b
        //4	        max = b	            30	            Final answer
    }
}
